import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class SimpleClient
{
        private static Socket socket;
        private static DataOutputStream out;
        private static Scanner keyboard;
        private int id;

        private static DataInputStream in;
        public static final String STOP_STRING = "##";

        private static Board game;
        private static int color; //0 is white, 1 is black

        public SimpleClient()
        {
            try
            {
                initializeOuter();
                keyboard=new Scanner(System.in);
                id = 0;
                game = Game.gameSetup();
                color = 0;
                //sendGameState();
            }
            catch (IOException e)
            {
                e.printStackTrace();
            }

        }

        private static void initializeOuter() throws IOException
        {
            socket=new Socket("127.0.0.1", SimpleServer.PORT);
            out =new DataOutputStream(socket.getOutputStream());
            in=new DataInputStream(new BufferedInputStream(socket.getInputStream()));
        }

        private void sendGameState() throws IOException
        {
            String line="";
            while (!line.equals(Server.STOP_STRING)) {
                line=keyboard.nextLine();
                int start=line.indexOf(":");
                int stop=line.lastIndexOf(":");
                String command = line.substring(0, start);
                if (command.equals("join")) {
                    setId(Integer.parseInt(line.substring(start+1,stop)));
                    System.out.println("joined_room: "+line.substring(start+1,stop));//the format of this command is join:id_number:
                }
                out.writeUTF(line);
            }
            close();
        }

        private void readMessages() throws IOException
        {
            String line = "";
            while (!line.equals(STOP_STRING)) {
                line=in.readUTF();
            }
        }






        public static void gameLoop() throws IOException
        {
            String line;
            System.out.print("What color? : ");
            color=keyboard.nextInt();
            keyboard.nextLine();
            while (true) {    
                System.out.print("Make a move: ");
                line=keyboard.nextLine();
                stringToMove(line);
                boardPrinter();

                out.writeUTF(color+":"+line);
                
                String newSend = "";
                boolean contVar = false;
                switch (color)
                {
                    case 0:
                        while(!contVar)
                        {
                            newSend = in.readUTF();
                            if (newSend.substring(0,1).equals("1"))
                            {
                                stringToMove(newSend);
                                contVar=true;
                            }
                            else
                            {
                                out.writeUTF(newSend);
                            }
                        }
                        break;
                    case 1:
                        while(!contVar)
                        {
                            newSend = in.readUTF();
                            if (newSend.substring(0,1).equals("0"))
                            {
                                stringToMove(newSend);
                                contVar=true;
                            }
                            else
                            {
                                out.writeUTF(newSend);
                            }
                        }
                        break;
                }
                boardPrinter();
            }
        }


        public static void stringToMove(String set)
        {
            int[] theMove = new int[4];
            String moveSetString = set.substring(set.indexOf("[")+1,set.indexOf("]"));
            for (int i = 0; i < 8; i=i+2) //the +2 thing might seem random but I'm doing this to skip the commas that I put in the move_set command
            {
                theMove[i/2]=Integer.parseInt(""+moveSetString.charAt(i)); //i don't know the parseInt equivalent for chars so I turn it to a string.
            }
            game.movePiece(theMove);
        }

        public static void boardPrinter()
        {
            System.out.print("\n----0----1----2----3----4----5----6----7---\n");
            for (int i = 0; i < game.getRows(); i++)
            {
                System.out.print(i + " ");
                for(int y = 0; y < game.getColumns(); y++)
                {
                    System.out.print("| " + game.getPiece(i,y) + " "); //print the piece in a certain spot
                }
                System.out.println("|");
                System.out.print("-------------------------------------------\n"); //New line print for the board
            }
        }


        private static void close() throws IOException
        {
            in.close();
            socket.close();
            out.close();
            keyboard.close();
        }

        public void setId(int i)
        {
            id=i;
        }

        public static void main(String[] args) throws IOException
        {
            new SimpleClient();
            gameLoop();
        }
}