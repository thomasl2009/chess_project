import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
public class Server
{
    private ServerSocket server;
    private DataInputStream in;
    public static final int PORT = 3000;
    public static final String STOP_STRING = "##";

    //private ArrayList<InfoObject> games;

    public Server()
    {   
        try
        {
            server=new ServerSocket(PORT);
            //games = new ArrayList<InfoObject>();
            initializeConnections();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }

    private void initializeConnections() throws IOException
    {
        Socket clientSocket=server.accept();
        in=new DataInputStream(new BufferedInputStream(clientSocket.getInputStream()));
        readMessages();
        close();
    }

    private void close() throws IOException
    {
        try
        {
            in.close();
            server.close();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }

    private void readMessages() throws IOException
    {
        String line = "";
        while (!line.equals(STOP_STRING)) {
            line=in.readUTF();
            //System.out.println("refceived line: " + line);
            int start=line.indexOf(":");
            int stop=line.lastIndexOf(":");
            System.err.println("start=" + start + " stop=" + stop);
            String command = line.substring(0, start);
            System.out.println("the command is: "+command);
            if (command.equals("join")) {
                //games.add(new InfoObject(new int[8][8], Integer.parseInt(line.substring(start+1,stop)), "standard", line.substring(start+1,stop)));
                //System.out.println("games_now: "+games);
            }
            else if (command.equals("move_piece")) {
                int count = 0; 
                //while (games.get(count).getId() != Integer.parseInt(line.substring(start+1,line.indexOf("!")))) {
                //    count++;
                //}
                int[] theMove = new int[4];
                String moveSetString = line.substring(line.indexOf("!")+2,stop);
                for (int i = 0; i < 8; i=i+2) //the +2 thing might seem random but I'm doing this to skip the commas that I put in the move_set command
                {
                    theMove[i/2]=Integer.parseInt(""+moveSetString.charAt(i)); //i don't know the parseInt equivalent for chars so I turn it to a string.
                }
                //games.get(count).movePiece(theMove);

                System.out.println("moving piece on server");
            }
            else if(command.equals("print_board"))
            {
                int count = 0; 
                //while (games.get(count).getId() != Integer.parseInt(line.substring(start+1,stop))) {
                    count++;
                }
                System.out.print("\n----0----1----2----3----4----5----6----7---\n");
               /* for (int i = 0; i < games.get(count).getRows(); i++)
                {
                    System.out.print(i + " ");
                    for(int y = 0; y < games.get(count).getColumns(); y++)
                    {
                        System.out.print("| " + games.get(count).getPiece(i,y) + " "); //print the piece in a certain spot
                    }
                    System.out.println("|");
                    System.out.print("-------------------------------------------\n"); //New line print for the board
                }
            }*/
            System.out.println(line);
        }
    }

    

    public static void main(String[] args)
    {
        new Server();
    }
}