import java.util.ArrayList;

public class Pawn extends FirstMovePlayablePiece
{
    public Pawn(String cChoice)
    {
        super(cChoice, false);
    }
    
    public String toString()
    {
        return getColor().substring(0,1) + "P";
    }
    
    public ArrayList<int[]> getValidCaptureMoves(Board checkBoard, int r, int c)
    {
        ArrayList<int[]> validMoves = new ArrayList<int[]>();
        if ( getColor().equals("Black") )
        {
            for (int i = 0; i < 3; i = i + 2)
            {
                if (checkBoard.spotInGrid(r+1,c+(i-1))) //Only add the spot if it is in the board
                {
                    if ( !(checkBoard.getPiece(r+1,c+(i-1)) instanceof NullPiece) && !(checkBoard.getPiece(r+1,c+(i-1)).getColor().equals(getColor())) )
                    {
                        int[] spotToAdd = {r+1,c+(i-1)};
                        validMoves.add(spotToAdd);
                    }
                }
            }
        }
        else if ( getColor().equals("White") )
        {
            for (int i = 0; i < 3; i = i + 2)
            {
                if (checkBoard.spotInGrid(r-1,c+(i-1))) //Only add the spot if it is in the board
                {
                    if ( !(checkBoard.getPiece(r-1,c+(i-1)) instanceof NullPiece) && !(checkBoard.getPiece(r-1,c+(i-1)).getColor().equals(getColor())) )
                    {
                        int[] spotToAdd = {r-1,c+(i-1)};
                        validMoves.add(spotToAdd);
                    }
                }
            }
        }
        return validMoves;
    }
    
    public ArrayList<int[]> getValidMoves(Board checkBoard, int r, int c)
    {
        ArrayList<int[]> validMoves = new ArrayList<int[]>();
        if ( getColor().equals("Black") )
        {
            /*if (checkBoard.spotInGrid(r+2,c) && (r == 1) ) //Only add the spot if it is in the board
            {
                if ( checkBoard.getPiece(r+2,c) instanceof NullPiece )
                {
                    int[] spotToAdd = {r+2,c};
                    validMoves.add(spotToAdd);
                }
            }*/
            if (checkBoard.spotInGrid(r+1,c)) //Only add the spot if it is in the board
            {
                if ( checkBoard.getPiece(r+1,c) instanceof NullPiece )
                {
                    int[] spotToAdd = {r+1,c};
                    validMoves.add(spotToAdd);
                }
            }
        }
        else if ( getColor().equals("White") )
        {
            /*if (checkBoard.spotInGrid(r-2,c) && (r == checkBoard.getRows()-2) ) //Only add the spot if it is in the board
            {
                if ( checkBoard.getPiece(r-2,c) instanceof NullPiece )
                {
                    int[] spotToAdd = {r-2,c};
                    validMoves.add(spotToAdd);
                }
            }*/
            if (checkBoard.spotInGrid(r-1,c)) //Only add the spot if it is in the board
            {
                if ( checkBoard.getPiece(r-1,c) instanceof NullPiece )
                {
                    int[] spotToAdd = {r-1,c};
                    validMoves.add(spotToAdd);
                }
            }
        }
        return validMoves;
    }
    
    public ArrayList<int[]> getValidFirstMoves(Board checkBoard, int r, int c)
    {
        ArrayList<int[]> validMoves = new ArrayList<int[]>();
        if ( getColor().equals("White") )
        {
            if ( checkBoard.spotInGrid(r-2, c) && checkBoard.getPiece(r-2,c) instanceof NullPiece && checkBoard.getPiece(r-1,c) instanceof NullPiece)
            {
                int[] spotToAdd = {r-2,c};
                validMoves.add(spotToAdd);
            }
        }
        if ( getColor().equals("Black") )
        {
            if ( checkBoard.spotInGrid(r+2, c) && checkBoard.getPiece(r+2,c) instanceof NullPiece && checkBoard.getPiece(r+1,c) instanceof NullPiece)
            {
                int[] spotToAdd = {r+2,c};
                validMoves.add(spotToAdd);
            }
        }
        return validMoves;
    }
}