import java.util.ArrayList;

public class Checker extends PlayablePiece
{
    public Checker(String cChoice)
    {
        super(cChoice, false);
    }
    
    public String toString()
    {
        return getColor().substring(0,1) + "C";
    }
    
    public ArrayList<int[]> getValidMoves(Board checkBoard, int r, int c)
    {
        ArrayList<int[]> validMoves = new ArrayList<int[]>();
        if (getColor().equals("White"))
        {
            int[] leftSpot = {r-1,c-1};
            if (checkBoard.spotInGrid(r-1, c-1) && checkBoard.getPiece(r-1,c-1) instanceof NullPiece)
            {
                validMoves.add(leftSpot);
            }
            int[] rightSpot = {r-1,c+1};
            if (checkBoard.spotInGrid(r-1, c+1) && checkBoard.getPiece(r-1,c+1) instanceof NullPiece)
            {
                validMoves.add(rightSpot);
            }
        }
        else if (getColor().equals("Black"))
        {
            int[] leftSpot = {r+1,c-1};
            if (checkBoard.spotInGrid(r+1, c-1) && checkBoard.getPiece(r+1,c-1) instanceof NullPiece)
            {
                validMoves.add(leftSpot);
            }
            int[] rightSpot = {r+1,c+1};
            if (checkBoard.spotInGrid(r+1, c+1) && checkBoard.getPiece(r+1,c+1) instanceof NullPiece)
            {
                validMoves.add(rightSpot);
            }
        }
        return validMoves;
    }
    
    public ArrayList<int[]> getValidCaptureMoves(Board checkBoard, int r, int c) //The can only capture a piece by jumping over another.
    {
        ArrayList<int[]> validMoves = new ArrayList<int[]>();
        
        if (getColor().equals("White"))
        {
            if (checkBoard.spotInGrid(r-1, c-1) && checkBoard.getPiece(r-1,c-1) instanceof PlayablePiece)
            {
                int[] leftSpot = {r-2,c-2};
                if (checkBoard.spotInGrid(r-2,c-2))
                {
                    validMoves.add(leftSpot);
                }
            }
            if (checkBoard.spotInGrid(r-1, c+1) && checkBoard.getPiece(r-1,c+1) instanceof PlayablePiece)
            {
                int[] rightSpot = {r-2,c+2};
                if (checkBoard.spotInGrid(r-2,c+2))
                {
                    validMoves.add(rightSpot);
                }
            }
        }
        else if (getColor().equals("Black"))
        {
            if (checkBoard.spotInGrid(r+1, c-1) && checkBoard.getPiece(r+1,c-1) instanceof PlayablePiece)
            {
                int[] leftSpot = {r+2,c-2};
                if (checkBoard.spotInGrid(r+2,c-2))
                {
                    validMoves.add(leftSpot);
                }
            }
            if (checkBoard.spotInGrid(r+1, c+1) && checkBoard.getPiece(r+1,c+1) instanceof PlayablePiece)
            {
                int[] rightSpot = {r+2,c+2};
                if (checkBoard.spotInGrid(r+2,c+2))
                {
                    validMoves.add(rightSpot);
                }
            }
        }
        return validMoves;
    }
}