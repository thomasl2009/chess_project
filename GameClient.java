import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;



public class GameClient
{


        private Board b;
        private BoardRenderer renderer;
        private InputHandler inputer;
        private MoveValidator validator;
        private StandardWinChecker winChecker;
        private Socket socket;
        private DataInputStream in;
        private DataOutputStream out;
        private Scanner keyboard;
        private int id;

        public GameClient()
        {
            try
            {
                socket=new Socket("127.0.0.1", Server.PORT);
                in=new DataInputStream(new BufferedInputStream(socket.getInputStream()));
                out =new DataOutputStream(socket.getOutputStream());
                keyboard=new Scanner(System.in);
                id = 0;

                b = gameSetup();
                renderer = new BoardRenderer();
                inputer = new InputHandler();
                validator = new MoveValidator();
                winChecker = new StandardWinChecker();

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
                ShowImageJFrame showBoard = new ShowImageJFrame("chess_demo.jpg",b,100);//This seems pointless as I dispose it later and the re-initialize BUT without this I would not be able to dispose before making a new window so these windows would stack if this call was made inside the loop, and I'd only be able to dispose once every 2 windows created so this is necessary.
                while (!line.equals(Server.STOP_STRING))
                {
                    showBoard.dispose();
                    showBoard = new ShowImageJFrame("chess_demo.jpg",b,100);

                    boolean isValidMove = false;
                    int[] moveChoice = new int[4];
                    while(!isValidMove)
                    {
                        while (!showBoard.getTwice()/*(showBoard.getMoves()[3] == 0  && showBoard.getTwice() == true) || ((showBoard.getMoves()[3] != 0) && (showBoard.getTwice() == false))*/ ) {
                            //System.out.println(Arrays.toString(showBoard.getMoves()) + " twice is " + showBoard.getTwice());
                            try {
                                Thread.sleep(1000);
                            }
                            catch (Exception e) {
                                System.out.println(e);
                            }
                        }


                        //moveChoice = inputer.createMove();
                        moveChoice=showBoard.getMoves();

                        showBoard.resetMoves();

                        System.out.println(showBoard.getTwice()+"move validity " + validator.validateMove(b, moveChoice, "White"));
                        isValidMove = validator.validateMove(b, moveChoice, "White");
                    }
                    b.movePiece(moveChoice);
                    line = "[";
                    for (int i = 0; i < 4; i++) //This is super janky but I thought it was funny so I did it like this
                    {
                        line = line + moveChoice[i] + ",";
                    }
                    line = line.substring(0,line.length()-1); //cut the last comma
                    line = line + "]";


                    showBoard.dispose(); //This took so long to figure out but this method can be used to remove the "resources" for my windows to display the existing window, allowing the window to disappear then reappear without them stacking on top of one another.
                    showBoard = new ShowImageJFrame("chess_demo.jpg",b,100);

                    out.writeUTF(line);
                    
                    String theirMove = in.readUTF();

                    //System.out.println("They moved " + theirMove);

                    if (theirMove.equals("1"))
                    {
                        theirMove = in.readUTF();
                    }
                    if (theirMove.substring(0,6).equals("winner"))//checks if win message has been returned.
                    {
                        System.out.println("Winner is White!!");
                        showBoard.dispose();
                        break;
                    }
                    System.out.println("They moved " + theirMove);
                    int[] theyMoved = new int[4];
                    theyMoved[0] = Integer.parseInt(theirMove.substring(1,2));
                    theyMoved[1] = Integer.parseInt(theirMove.substring(3,4));
                    theyMoved[2] = Integer.parseInt(theirMove.substring(5,6));
                    theyMoved[3] = Integer.parseInt(theirMove.substring(7,8));
                    b.movePiece(theyMoved);
                    
                    boolean theyWon = checkKing("White");
                    if (!theyWon)
                    {
                        out.writeUTF("Black wins");
                        System.out.println("Winner is Black!!");
                        showBoard.dispose();
                        break;
                    }
                    else
                    {
                        out.writeUTF("No winner");
                    }
                    

                }
            }
            else if (id == 2)
            {
                ShowImageJFrame showBoard = new ShowImageJFrame("chess_demo.jpg",b,1000);
                while (!line.equals(Server.STOP_STRING))
                {
                    
                    String theirMove = in.readUTF();
                    if (theirMove.equals("2"))
                    {
                        theirMove = in.readUTF();
                    }
                    if (theirMove.contains("winner"))//checks if win message has been returned.
                    {
                        System.out.println("Winner is Black!!");
                        showBoard.dispose();
                        break;
                    }
                    System.out.println("They moved " + theirMove);
                    
                    int[] theyMoved = new int[4];
                    theyMoved[0] = Integer.parseInt(theirMove.substring(1,2));
                    theyMoved[1] = Integer.parseInt(theirMove.substring(3,4));
                    theyMoved[2] = Integer.parseInt(theirMove.substring(5,6));
                    theyMoved[3] = Integer.parseInt(theirMove.substring(7,8));
                    b.movePiece(theyMoved);
                    boolean theyWon = checkKing("Black");
                    if (!theyWon)
                    {
                        out.writeUTF("White wins");
                        System.out.println("Winner is White!!");
                        showBoard.dispose();
                        break;
                    }
                    else
                    {
                        out.writeUTF("No winner");
                    }

                    showBoard.dispose();
                    showBoard = new ShowImageJFrame("chess_demo.jpg",b,1000);

                    boolean isValidMove = false;
                    int[] moveChoice = new int[4];
                    while(!isValidMove)
                    {
                        while (!showBoard.getTwice()/*(showBoard.getMoves()[3] == 0  && showBoard.getTwice() == true) || ((showBoard.getMoves()[3] != 0) && (showBoard.getTwice() == false))*/ ) {
                            //System.out.println(Arrays.toString(showBoard.getMoves()) + " twice is " + showBoard.getTwice());
                            try {
                                Thread.sleep(1000);
                            }
                            catch (Exception e) {
                                System.out.println(e);
                            }
                        }


                        //moveChoice = inputer.createMove();
                        moveChoice=showBoard.getMoves();

                        showBoard.resetMoves();

                        System.out.println(showBoard.getTwice()+"move validity " + validator.validateMove(b, moveChoice, "Black"));
                        isValidMove = validator.validateMove(b, moveChoice, "Black");
                    }
                    b.movePiece(moveChoice);
                    line = "[";
                    for (int i = 0; i < 4; i++) //This is super janky but I thought it was funny so I did it like this
                    {
                        line = line + moveChoice[i] + ",";
                    }
                    line = line.substring(0,line.length()-1); //cut the last comma
                    line = line + "]";


                    showBoard.dispose();
                    showBoard = new ShowImageJFrame("chess_demo.jpg",b,1000);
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
            new GameClient();
        }
    
    public static Board gameSetup()
    {
        Board startingBoard = new Board(8,8);
        for (int i = 0; i < 8; i++)//Creating Pawns
        {
            startingBoard.placePiece(6, i, new Pawn("White"));
        }
        for (int i = 0; i < 8; i++)//Creating Pawns
        {
            startingBoard.placePiece(1, i, new Pawn("Black"));
        }
        for (int i = 0; i < 8; i=i+7)//Creating Rooks
        {
            startingBoard.placePiece(7, i, new Rook("White"));
        }
        for (int i = 0; i < 8; i=i+7)//Creating Rooks
        {
            startingBoard.placePiece(0, i, new Rook("Black"));
        }
        for (int i = 1; i < 7; i=i+5)//Creating Knights
        {
            startingBoard.placePiece(7, i, new Knight("White"));
        }
        for (int i = 1; i < 7; i=i+5)//Creating Knights
        {
            startingBoard.placePiece(0, i, new Knight("Black"));
        }
        for (int i = 2; i < 6; i=i+3)//Creating Bishops
        {
            startingBoard.placePiece(7, i, new Bishop("White"));
        }
        for (int i = 2; i < 6; i=i+3)//Creating Bishops
        {
            startingBoard.placePiece(0, i, new Bishop("Black"));
        }
        startingBoard.placePiece(7, 4, new King("White"));//Creating Kings
        startingBoard.placePiece(0, 4, new King("Black"));
        startingBoard.placePiece(7, 3, new Queen("White"));//Creating Queens
        startingBoard.placePiece(0, 3, new Queen("Black"));
        startingBoard.placePiece(4, 2, new Wall());
        startingBoard.placePiece(4, 1, new Checker("White"));
        startingBoard.placePiece(3, 5, new Wall());
        startingBoard.placePiece(3, 6, new Checker("Black"));
        startingBoard.placePiece(6, 2, new Ninja("White"));
        startingBoard.placePiece(1, 5, new Ninja("Black"));
        startingBoard.placePiece(5, 7, new Ninja("White"));
        startingBoard.placePiece(2, 0, new Ninja("Black"));
        startingBoard.placePiece(6, 5, new Checker("White"));//replacing some pawns
        startingBoard.placePiece(1, 2, new Checker("Black"));
        startingBoard.placePiece(6, 0, new NullPiece());//replacing corner pawns so ninja cannot instantly capture rook
        startingBoard.placePiece(1, 7, new NullPiece());
        startingBoard.placePiece(5, 0, new Pawn("White"));
        startingBoard.placePiece(2, 7, new Pawn("Black"));
        startingBoard.placePiece(6, 7, new NullPiece());
        startingBoard.placePiece(1, 0, new NullPiece());
        startingBoard.placePiece(0, 0, new Bird("Black"));
        startingBoard.placePiece(7, 7, new Bird("White"));
        startingBoard.placePiece(7, 5, new Hunter("White"));
        startingBoard.placePiece(0, 2, new Hunter("Black"));

        return startingBoard;
    }

    public boolean checkKing(String color)
    {
        for (int r = 0; r < b.getRows(); r++)
        {
            for (int c = 0; c < b.getColumns(); c++)
            {
                Piece thisP = b.getPiece(r, c);
                if (thisP instanceof King && thisP.getColor().equals(color))
                {
                    return true;
                }
            }
        }
        return false;
    }
}











