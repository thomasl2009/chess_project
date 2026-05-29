import java.util.ArrayList;

public class Queen extends PlayablePiece
{
    public Queen(String cChoice)
    {
        super(cChoice, false);
    }
    
    public String toString()
    {
        return getColor().substring(0,1) + "Q";
    }
    
    public ArrayList<int[]> getValidMoves(Board checkBoard, int r, int c)
    {
        ArrayList<int[]> validMoves = new ArrayList<int[]>();
        for (int i = 0; i < 4; i++)
        {
            switch (i)
            {
                case 0:
                    for (int y = r-1; y >= 0; y--) //checking upwards
                    {
                        Piece pieceToCheck = checkBoard.getPiece(y, c);
                        if ( pieceToCheck instanceof NullPiece )
                        {
                            int[] spotToAdd = {y,c};
                            validMoves.add(spotToAdd);
                        }
                        else if (pieceToCheck instanceof Wall)
                        {
                            break;
                        }
                        else if ( !(pieceToCheck.getColor().equals(getColor())) ) //We know it must be a PlayablePiece
                        {
                            int[] spotToAdd = {y,c};
                            validMoves.add(spotToAdd);
                            break;
                        }
                        else
                        {
                            break; //We know there is a 'friendly' piece there
                        }
                    }
                    break;
                case 1:
                    for (int y = r+1; y < (checkBoard.getRows()); y++) //checking downwards
                    {
                        Piece pieceToCheck = checkBoard.getPiece(y, c);
                        if ( pieceToCheck instanceof NullPiece )
                        {
                            int[] spotToAdd = {y,c};
                            validMoves.add(spotToAdd);
                        }
                        else if (pieceToCheck instanceof Wall)
                        {
                            break;
                        }
                        else if ( !(pieceToCheck.getColor().equals(getColor())) ) //We know it must be a PlayablePiece
                        {
                            int[] spotToAdd = {y,c};
                            validMoves.add(spotToAdd);
                            break;
                        }
                        else
                        {
                            break; //We know there is a 'friendly' piece there
                        }
                    }
                    break;
                case 2:
                    for (int y = c-1; y >= 0; y--) //checking to the left
                    {
                        Piece pieceToCheck = checkBoard.getPiece(r, y);
                        if ( pieceToCheck instanceof NullPiece )
                        {
                            int[] spotToAdd = {r, y};
                            validMoves.add(spotToAdd);
                        }
                        else if (pieceToCheck instanceof Wall)
                        {
                            break;
                        }
                        else if ( !(pieceToCheck.getColor().equals(getColor())) ) //We know it must be a PlayablePiece
                        {
                            int[] spotToAdd = {r, y};
                            validMoves.add(spotToAdd);
                            break;
                        }
                        else
                        {
                            break; //We know there is a 'friendly' piece there
                        }
                    }
                    break;
                case 3:
                    for (int y = c+1; y < (checkBoard.getColumns()); y++) //checking to the right
                    {
                        Piece pieceToCheck = checkBoard.getPiece(r, y);
                        if ( pieceToCheck instanceof NullPiece )
                        {
                            int[] spotToAdd = {r, y};
                            validMoves.add(spotToAdd);
                        }
                        else if (pieceToCheck instanceof Wall)
                        {
                            break;
                        }
                        else if ( !(pieceToCheck.getColor().equals(getColor())) ) //We know it must be a PlayablePiece
                        {
                            int[] spotToAdd = {r, y};
                            validMoves.add(spotToAdd);
                            break;
                        }
                        else
                        {
                            break; //We know there is a 'friendly' piece there
                        }
                    }
                    break;
            }
        }
        for (int i = 0; i < 4; i++)
        {
            int pace = 1;
            int ySpot;
            int xSpot;
            switch (i)
            {
                case 0:
                    ySpot = r-pace;
                    xSpot =c-pace;
                    while (ySpot >= 0 && xSpot >= 0) //checking up and to left
                    {
                        Piece pieceToCheck = checkBoard.getPiece(ySpot, xSpot);
                        if ( pieceToCheck instanceof NullPiece )
                        {
                            int[] spotToAdd = {ySpot,xSpot};
                            validMoves.add(spotToAdd);
                        }
                        else if (pieceToCheck instanceof Wall)
                        {
                            break;
                        }
                        else if ( !(pieceToCheck.getColor().equals(getColor())) ) //We know it must be a PlayablePiece
                        {
                            int[] spotToAdd = {ySpot,xSpot};
                            validMoves.add(spotToAdd);
                            break;
                        }
                        else
                        {
                            break; //We know there is a 'friendly' piece there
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
                        Piece pieceToCheck = checkBoard.getPiece(ySpot, xSpot);//checking up and to right
                        if ( pieceToCheck instanceof NullPiece )
                        {
                            int[] spotToAdd = {ySpot,xSpot};
                            validMoves.add(spotToAdd);
                        }
                        else if (pieceToCheck instanceof Wall)
                        {
                            break;
                        }
                        else if ( !(pieceToCheck.getColor().equals(getColor())) ) //We know it must be a PlayablePiece
                        {
                            int[] spotToAdd = {ySpot,xSpot};
                            validMoves.add(spotToAdd);
                            break;
                        }
                        else
                        {
                            break; //We know there is a 'friendly' piece there
                        }
                        pace++;
                        ySpot = r-pace;
                        xSpot = c+pace;
                    }
                    break;
                case 2:
                    ySpot = r+pace;
                    xSpot =c-pace;
                    while (ySpot < checkBoard.getRows() && xSpot >= 0)
                    {
                        Piece pieceToCheck = checkBoard.getPiece(ySpot, xSpot);//checking down and to left
                        if ( pieceToCheck instanceof NullPiece )
                        {
                            int[] spotToAdd = {ySpot,xSpot};
                            validMoves.add(spotToAdd);
                        }
                        else if (pieceToCheck instanceof Wall)
                        {
                            break;
                        }
                        else if ( !(pieceToCheck.getColor().equals(getColor())) ) //We know it must be a PlayablePiece
                        {
                            int[] spotToAdd = {ySpot,xSpot};
                            validMoves.add(spotToAdd);
                            break;
                        }
                        else
                        {
                            break; //We know there is a 'friendly' piece there
                        }
                        pace++;
                        ySpot = r+pace;
                        xSpot = c-pace;
                    }
                    break;
                case 3:
                    
                    ySpot = r+pace;
                    xSpot =c+pace;
                    while (ySpot < checkBoard.getRows() && xSpot < checkBoard.getColumns())
                    {
                        Piece pieceToCheck = checkBoard.getPiece(ySpot, xSpot);//checking down and to right
                        if ( pieceToCheck instanceof NullPiece )
                        {
                            int[] spotToAdd = {ySpot,xSpot};
                            validMoves.add(spotToAdd);
                        }
                        else if (pieceToCheck instanceof Wall)
                        {
                            break;
                        }
                        else if ( !(pieceToCheck.getColor().equals(getColor())) ) //We know it must be a PlayablePiece
                        {
                            int[] spotToAdd = {ySpot,xSpot};
                            validMoves.add(spotToAdd);
                            break;
                        }
                        else
                        {
                            break; //We know there is a 'friendly' piece there
                        }
                        pace++;
                        ySpot = r+pace;
                        xSpot = c+pace;
                    }
                    break;
            }
        }
        return validMoves;
    }
    
    public ArrayList<int[]> getValidCaptureMoves(Board checkBoard, int r, int c)
    {
        return getValidMoves(checkBoard, r, c);
    }
}