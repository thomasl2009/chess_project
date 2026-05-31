import java.util.ArrayList;

public class Ninja extends PlayablePiece
{
    public Ninja(String cChoice)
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
        if (getColor().equals("White"))
        {
            for (int i = 0; i < 3; i++)
            {
                switch (i)
                {
                    case 0:
                        for (int y = r-1; y >= 0; y--)
                        {
                            Piece pieceToCheck = checkBoard.getPiece(y, c);
                            
                            if ((pieceToCheck instanceof Wall || !(pieceToCheck instanceof NullPiece)) && checkBoard.spotInGrid(y-1,c)) 
                            {
                                int[] spotToAdd = {y-1,c};
                                validMoves.add(spotToAdd);
                                break;
                            }
                        }
                        break;
                    case 1:
                        for (int y = c-1; y >= 0; y--) 
                        {
                            Piece pieceToCheck = checkBoard.getPiece(r, y);
                            
                            if ((pieceToCheck instanceof Wall || !(pieceToCheck instanceof NullPiece))  && checkBoard.spotInGrid(r,y-1)) 
                            {
                                int[] spotToAdd = {r,y-1};
                                validMoves.add(spotToAdd);
                                break;
                            }
                        }
                        break;
                    case 2:
                        for (int y = c+1; y < (checkBoard.getColumns()); y++)
                        {
                            Piece pieceToCheck = checkBoard.getPiece(r, y);
                            
                            if ((pieceToCheck instanceof Wall || !(pieceToCheck instanceof NullPiece))  && checkBoard.spotInGrid(r,y+1)) 
                            {
                                int[] spotToAdd = {r,y+1};
                                validMoves.add(spotToAdd);
                                break;
                            }
                        }
                        break;
                }
            }
            for (int i = 0; i < 2; i++)
            {
                int pace = 1;
                int ySpot;
                int xSpot;
                switch (i)
                {
                    case 0:
                        ySpot = r-pace;
                        xSpot =c-pace;
                        while (ySpot >= 0 && xSpot >= 0)
                        {
                            Piece pieceToCheck = checkBoard.getPiece(ySpot, xSpot);
                            if ((pieceToCheck instanceof Wall || !(pieceToCheck instanceof NullPiece))  && checkBoard.spotInGrid(ySpot-1,xSpot-1)) 
                            {
                                int[] spotToAdd = {ySpot-1,xSpot-1};
                                validMoves.add(spotToAdd);
                                break;
                            }
                            pace++;
                            ySpot = r-pace;
                            xSpot = c-pace;
                        }
                        break;
                    case 1:
                        ySpot = r-pace;
                        xSpot =c+pace;
                        while (ySpot >= 0 && xSpot < checkBoard.getColumns())
                        {
                            Piece pieceToCheck = checkBoard.getPiece(ySpot, xSpot);
                            if ((pieceToCheck instanceof Wall || !(pieceToCheck instanceof NullPiece)) && checkBoard.spotInGrid(ySpot-1,xSpot+1))
                            {
                                int[] spotToAdd = {ySpot-1,xSpot+1};
                                validMoves.add(spotToAdd);
                                break;
                            }
                            pace++;
                            ySpot = r-pace;
                            xSpot = c+pace;
                        }
                        break;
                }
            }
        }
        else if (getColor().equals("Black"))
        {
            for (int i = 0; i < 3; i++)
            {
                switch (i)
                {
                    case 0:
                        for (int y = r+1; y  < checkBoard.getRows(); y++)
                        {
                            Piece pieceToCheck = checkBoard.getPiece(y, c);
                            
                            if ((pieceToCheck instanceof Wall || !(pieceToCheck instanceof NullPiece)) && checkBoard.spotInGrid(y+1,c)) 
                            {
                                int[] spotToAdd = {y+1,c};
                                validMoves.add(spotToAdd);
                                break;
                            }
                        }
                        break;
                    case 1:
                        for (int y = c-1; y >= 0; y--) 
                        {
                            Piece pieceToCheck = checkBoard.getPiece(r, y);
                            
                            if ((pieceToCheck instanceof Wall || !(pieceToCheck instanceof NullPiece))  && checkBoard.spotInGrid(r,y-1)) 
                            {
                                int[] spotToAdd = {r,y-1};
                                validMoves.add(spotToAdd);
                                break;
                            }
                        }
                        break;
                    case 2:
                        for (int y = c+1; y < (checkBoard.getColumns()); y++)
                        {
                            Piece pieceToCheck = checkBoard.getPiece(r, y);
                            
                            if ((pieceToCheck instanceof Wall || !(pieceToCheck instanceof NullPiece))  && checkBoard.spotInGrid(r,y+1)) 
                            {
                                int[] spotToAdd = {r,y+1};
                                validMoves.add(spotToAdd);
                                break;
                            }
                        }
                        break;
                }
            }
            for (int i = 0; i < 2; i++)
            {
                int pace = 1;
                int ySpot;
                int xSpot;
                switch (i)
                {
                    case 0:
                        ySpot = r+pace;
                        xSpot =c-pace;
                        while (ySpot < checkBoard.getRows() && xSpot >= 0)
                        {
                            Piece pieceToCheck = checkBoard.getPiece(ySpot, xSpot);
                            if ((pieceToCheck instanceof Wall || !(pieceToCheck instanceof NullPiece))  && checkBoard.spotInGrid(ySpot+1,xSpot-1)) 
                            {
                                int[] spotToAdd = {ySpot+1,xSpot-1};
                                validMoves.add(spotToAdd);
                                break;
                            }
                            pace++;
                            ySpot = r+pace;
                            xSpot = c-pace;
                        }
                        break;
                    case 1:
                        ySpot = r+pace;
                        xSpot =c+pace;
                        while (ySpot < checkBoard.getRows() && xSpot < checkBoard.getColumns())
                        {
                            Piece pieceToCheck = checkBoard.getPiece(ySpot, xSpot);
                            if ((pieceToCheck instanceof Wall || !(pieceToCheck instanceof NullPiece)) && checkBoard.spotInGrid(ySpot+1,xSpot+1))
                            {
                                int[] spotToAdd = {ySpot+1,xSpot+1};
                                validMoves.add(spotToAdd);
                                break;
                            }
                            pace++;
                            ySpot = r+pace;
                            xSpot = c+pace;
                        }
                        break;
                }
            }
        }
        return validMoves;
    }
    
    public ArrayList<int[]> getValidCaptureMoves(Board checkBoard, int r, int c)
    {
        ArrayList<int[]> validMoves = getValidMoves(checkBoard, r, c);//can capture both arounh him and also by his teleporting move.
        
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
