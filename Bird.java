import java.util.ArrayList;

public class Bird extends PlayablePiece
{
    public Bird(String cChoice)
    {
        super(cChoice, false);
    }
    
    public String toString()
    {
        return getColor().substring(0,1) + "B";
    }
    
    public ArrayList<int[]> getValidMoves(Board checkBoard, int r, int c)
    {
        ArrayList<int[]> validMoves = new ArrayList<int[]>();
        for (int y = 0; y < checkBoard.getRows(); y++)
        {
            for (int x = 0; x < checkBoard.getColumns(); x++)
            {
                if (checkBoard.getPiece(y,x) instanceof NullPiece || checkBoard.getPiece(y,x) instanceof Wall)
                {
                    int[] spotToAdd = {y,x};
                    validMoves.add(spotToAdd);
                }
            }
        }
        return validMoves;
    }
    
    public ArrayList<int[]> getValidCaptureMoves(Board checkBoard, int r, int c)
    {
        ArrayList<int[]> validMoves = new ArrayList<int[]>();
        
        for (int y = 0; y < 3; y++)
        {
            for (int x = 0; x < 3; x++)
            {
                int rSpot = r+(x-1);
                int cSpot = c+(y-1);
                if ( checkBoard.spotInGrid( rSpot, cSpot ) && (rSpot != r || cSpot != c) && checkBoard.getPiece(rSpot, cSpot) instanceof PlayablePiece && !(checkBoard.getPiece(rSpot, cSpot).getColor().equals(getColor())) )
                {
                    int[] spotToAdd = {rSpot,cSpot};
                    validMoves.add(spotToAdd);
                }
            }
        }
        
        return validMoves;
    }
}
//checkers
//landmine
