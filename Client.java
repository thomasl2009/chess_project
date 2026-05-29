import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Client
{
        private Socket socket;
        private DataInputStream in;
        private DataOutputStream out;
        private Scanner keyboard;
        private int id;

        public Client()
        {
            try
            {
                socket=new Socket("127.0.0.1", Server.PORT);
                in=new DataInputStream(new BufferedInputStream(socket.getInputStream()));
                out =new DataOutputStream(socket.getOutputStream());
                keyboard=new Scanner(System.in);
                id = 0;
                sendGameState();
            }
            catch (IOException e)
            {
                e.printStackTrace();
            }

        }

        private void sendGameState() throws IOException
        {
            id = Integer.parseInt(in.readUTF());
            String line="";
            if (id == 1)
            {
                while (!line.equals(Server.STOP_STRING))
                {
                    line=keyboard.nextLine();
                    /*int start=line.indexOf(":");
                    int stop=line.lastIndexOf(":");
                    String command = line.substring(0, start);*/
                    /*if (command.equals("join")) {
                        setId(Integer.parseInt(line.substring(start+1,stop)));
                        System.out.println("joined_room: "+line.substring(start+1,stop));//the format of this command is join:id_number:
                    }*/
                    /*if (command.equals("move_piece")) {//the format of this command is move_piece:room_id![move_set]:
                        System.out.println("moving piece");
                    }*/
                    out.writeUTF(line);
                    String theirMove = in.readUTF();
                    System.out.println("They moved " + theirMove);
                }
            }
            else if (id == 2)
            {
                while (!line.equals(Server.STOP_STRING))
                {
                    String theirMove = in.readUTF();
                    System.out.println("They moved " + theirMove);
                    line=keyboard.nextLine();
                    /*int start=line.indexOf(":");
                    int stop=line.lastIndexOf(":");
                    String command = line.substring(0, start);*/
                    /*if (command.equals("join")) {
                        setId(Integer.parseInt(line.substring(start+1,stop)));
                        System.out.println("joined_room: "+line.substring(start+1,stop));//the format of this command is join:id_number:
                    }*/
                    /*if (command.equals("move_piece")) {//the format of this command is move_piece:room_id![move_set]:
                        System.out.println("moving piece");
                    }*/
                    out.writeUTF(line);
                }
            }


            
            close();
        }




        private void close() throws IOException
        {
            socket.close();
            in.close();
            out.close();
            keyboard.close();
        }

        public void setId(int i)
        {
            id=i;
        }

        public static void main(String[] args)
        {
            new Client();
        }
}