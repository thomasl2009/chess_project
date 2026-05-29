import java.util.ArrayList;

public class Knight extends PlayablePiece
{
    public Knight(String cChoice)
    {
        super(cChoice, false);
    }
    
    public String toString()
    {
        return getColor().substring(0,1) + "N";
    }
    
    public ArrayList<int[]> getValidMoves(Board checkBoard, int r, int c)
    {
        ArrayList<int[]> validMoves = new ArrayList<int[]>();
        for (int x = c-2; x <= c+2; x++) //start on the left
        {
            if (x == c) //skip over the middle column (which the knight is on)
            {
                continue;
            }
            if ( (c-x) < -1 || (c-x) > 1 )//
            {
                for (int y = r-1; y <= r+1; y=y+2) //start at the top
                {
                    if ( checkBoard.spotInGrid(y,x) )
                    {
                        if ( (checkBoard.getPiece(y,x) instanceof PlayablePiece && !(checkBoard.getPiece(y,x).getColor().equals(getColor()))) || checkBoard.getPiece(y,x) instanceof NullPiece )//checking if it is a capturable piece or empty spot
                        {
                            int[] spotToAdd = {y, x};
                            validMoves.add(spotToAdd);
                        }
                    }
                }
            }
            else
            {
                for (int y = r-2; y <= r+2; y=y+4) //start at the top
                {
                    if ( checkBoard.spotInGrid(y,x) )
                    {
                        if ( (checkBoard.getPiece(y,x) instanceof PlayablePiece && !(checkBoard.getPiece(y,x).getColor().equals(getColor()))) || checkBoard.getPiece(y,x) instanceof NullPiece )//same as above
                        {
                            int[] spotToAdd = {y, x};
                            validMoves.add(spotToAdd);
                        }
                    }
                }
            }
        }
        return validMoves;
    }
    
    public ArrayList<int[]> getValidCaptureMoves(Board checkBoard, int r, int c)
    {
        return getValidMoves(checkBoard, r, c);
    }
}