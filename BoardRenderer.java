public class BoardRenderer
{

    public void render(Board theBoard)
    {
        System.out.print("\n----0----1----2----3----4----5----6----7---\n");
        for (int i = 0; i < theBoard.getRows(); i++)
        {
            System.out.print(i + " ");
            for(int y = 0; y < theBoard.getColumns(); y++)
            {
                System.out.print("| " + theBoard.getPiece(i,y) + " "); //print the piece in a certain spot
            }
            System.out.println("|");
            System.out.print("-------------------------------------------\n"); //New line print for the board
        }
    }

    public void renderBoard(Board theBoard)
    {
        
    }
}