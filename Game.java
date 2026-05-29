
public class Game
{
    public static void main(String[] args)
    {
        Board b = gameSetup();
        
        BoardRenderer renderer = new BoardRenderer();
        InputHandler inputer = new InputHandler();
        MoveValidator validator = new MoveValidator();
        StandardWinChecker winChecker = new StandardWinChecker();
        
        
        renderer.render(b);
        String currentTurn = "White";
        
        String winner = "";
        while(true)
        {
            ShowImageJFrame showBoard = new ShowImageJFrame("chess_demo.jpg",b);

            if (currentTurn.equals("White"))
            {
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
                currentTurn = "Black";
                renderer.render(b);
                
                if ( !(winChecker.winCheck(b).equals("nobody")) )
                {
                    winner = winChecker.winCheck(b);
                    break;
                }
            }
            else
            {
                boolean isValidMove = false;
                int[] moveChoice = new int[4];
                while(!isValidMove)
                {

                    while (!showBoard.getTwice()/*(showBoard.getMoves()[3] == 0) || ((showBoard.getMoves()[3] != 0) && (showBoard.getTwice() == false)) */) {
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

                    //moveChoice = inputer.createMove();
                    isValidMove = validator.validateMove(b, moveChoice, "Black");
                }
                b.movePiece(moveChoice);
                currentTurn = "White";
                renderer.render(b);
                
                if ( !(winChecker.winCheck(b).equals("nobody")) )
                {
                    winner = winChecker.winCheck(b);
                    break;
                }
            }
        }
        System.out.println("The winner is: " + winner);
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
        return startingBoard;
    }
}












