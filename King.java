import java.util.ArrayList;

public class King extends FirstMovePlayablePiece
{
    
    public King(String cChoice)
    {
        super(cChoice, true);
        setHasMoved(false);
    }
    
    public String toString()
    {
        return getColor().substring(0,1) + "K";
    }
    
    public ArrayList<int[]> getValidMoves(Board checkBoard, int r, int c)
    {
        ArrayList<int[]> validMoves = new ArrayList<int[]>();
        
        for (int y = 0; y < 3; y++)
        {
            for (int x = 0; x < 3; x++)
            {
                int rSpot = r+(x-1);
                int cSpot = c+(y-1);
                if ( checkBoard.spotInGrid( rSpot, cSpot ) && (rSpot != r || cSpot != c) && !(checkBoard.getPiece(rSpot, cSpot).getColor().equals(getColor())) )
                {
                    int[] spotToAdd = {rSpot,cSpot};
                    validMoves.add(spotToAdd);
                }
            }
        }
        
        return validMoves;
    }
    
    public ArrayList<int[]> getValidCaptureMoves(Board checkBoard, int r, int c)
    {
        return getValidMoves(checkBoard, r, c);
    }
    
    public ArrayList<int[]> getValidFirstMoves(Board checkBoard, int r, int c) //for castleing
    {
        ArrayList<int[]> validMoves = getValidMoves(checkBoard, r, c);
        int[] kingCastle = new int[2];
        int[] queenCastle = new int[2];
        /*if (getColor().equals("Black"))
        {
            if (checkBoard.getPiece(r,c+1) instanceof NullPiece && checkBoard.getPiece(r,c+2) instanceof NullPiece && (checkBoard.getPiece(r,c+3) instanceof Rook && checkBoard.getPiece(r,c+3).getColor().equals(getColor())) )
            {
                System.out.println("yes b 1");
                kingCastle[0] = r;
                kingCastle[1] = c+2;
            }
            if (checkBoard.getPiece(r,c-1) instanceof NullPiece && checkBoard.getPiece(r,c-2) instanceof NullPiece && checkBoard.getPiece(r,c-3) instanceof NullPiece && (checkBoard.getPiece(r,c-4) instanceof Rook && checkBoard.getPiece(r,c-4).getColor().equals(getColor())))
            {
                System.out.println("yes b 2");
                queenCastle[0] = r;
                queenCastle[1] = c-3;
            }
        }
        else if (getColor().equals("White"))
        {
            if (checkBoard.getPiece(r,c+1) instanceof NullPiece && checkBoard.getPiece(r,c+2) instanceof NullPiece && (checkBoard.getPiece(r,c+3) instanceof Rook && checkBoard.getPiece(r,c+3).getColor().equals(getColor())) )
            {
                System.out.println("yes w 1");
                kingCastle[0] = r;
                kingCastle[1] = c+2;
            }
            if (checkBoard.getPiece(r,c-1) instanceof NullPiece && checkBoard.getPiece(r,c-2) instanceof NullPiece && checkBoard.getPiece(r,c-3) instanceof NullPiece && (checkBoard.getPiece(r,c-4) instanceof Rook && checkBoard.getPiece(r,c-4).getColor().equals(getColor())))
            {
                System.out.println("yes w 2");
                queenCastle[0] = r;
                queenCastle[1] = c-2;
            }
        }*/
        kingCastle[0] = r;
        queenCastle[0] = r;
        kingCastle[1] = c+2;
        queenCastle[1] = c-2;
        validMoves.add(kingCastle);
        validMoves.add(queenCastle);
        return validMoves;
    }
}