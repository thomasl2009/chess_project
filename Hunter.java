import java.util.ArrayList;

public class Hunter extends PlayablePiece
{

    private int cooldown;
    private int ammo;

    public Hunter(String cChoice)
    {
        super(cChoice, false);
        ammo = 3; //hunter can start with 3 ammo so it prevents him from being too overpowered
        cooldown = 0;
    }
    
    public String toString()
    {
        return getColor().substring(0,1) + "H";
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
                if (checkBoard.spotInGrid(rSpot, cSpot) && checkBoard.getPiece(rSpot, cSpot) instanceof NullPiece)
                {
                    int[] spotToAdd = {rSpot,cSpot};
                    validMoves.add(spotToAdd);
                }
            }
        }
        return validMoves;
    }
    
    public ArrayList<int[]> getValidCaptureMoves(Board checkBoard, int r, int c) //captures like a queen but needs the ammo and to be "reloaded" so it has a cooldown that has passed
    {
        ArrayList<int[]> validMoves = new ArrayList<int[]>();
        if (cooldown <= 0 && ammo > 0)
        {
            for (int i = 0; i < 4; i++)
            {
                switch (i)
                {
                    case 0:
                        for (int y = r-1; y >= 0; y--)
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
                            else if ( !(pieceToCheck.getColor().equals(getColor())) )
                            {
                                int[] spotToAdd = {y,c};
                                validMoves.add(spotToAdd);
                                break;
                            }
                            else
                            {
                                break;
                            }
                        }
                        break;
                    case 1:
                        for (int y = r+1; y < (checkBoard.getRows()); y++)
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
                            else if ( !(pieceToCheck.getColor().equals(getColor())) )
                            {
                                int[] spotToAdd = {y,c};
                                validMoves.add(spotToAdd);
                                break;
                            }
                            else
                            {
                                break;
                            }
                        }
                        break;
                    case 2:
                        for (int y = c-1; y >= 0; y--)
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
                            else if ( !(pieceToCheck.getColor().equals(getColor())) )
                            {
                                int[] spotToAdd = {r, y};
                                validMoves.add(spotToAdd);
                                break;
                            }
                            else
                            {
                                break;
                            }
                        }
                        break;
                    case 3:
                        for (int y = c+1; y < (checkBoard.getColumns()); y++)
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
                            else if ( !(pieceToCheck.getColor().equals(getColor())) )
                            {
                                int[] spotToAdd = {r, y};
                                validMoves.add(spotToAdd);
                                break;
                            }
                            else
                            {
                                break;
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
                        while (ySpot >= 0 && xSpot >= 0)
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
                            else if ( !(pieceToCheck.getColor().equals(getColor())) )
                            {
                                int[] spotToAdd = {ySpot,xSpot};
                                validMoves.add(spotToAdd);
                                break;
                            }
                            else
                            {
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
                            if ( pieceToCheck instanceof NullPiece )
                            {
                                int[] spotToAdd = {ySpot,xSpot};
                                validMoves.add(spotToAdd);
                            }
                            else if (pieceToCheck instanceof Wall)
                            {
                                break;
                            }
                            else if ( !(pieceToCheck.getColor().equals(getColor())) )
                            {
                                int[] spotToAdd = {ySpot,xSpot};
                                validMoves.add(spotToAdd);
                                break;
                            }
                            else
                            {
                                break;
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
                            else if ( !(pieceToCheck.getColor().equals(getColor())) )
                            {
                                int[] spotToAdd = {ySpot,xSpot};
                                validMoves.add(spotToAdd);
                                break;
                            }
                            else
                            {
                                break;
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
                            else if ( !(pieceToCheck.getColor().equals(getColor())) )
                            {
                                int[] spotToAdd = {ySpot,xSpot};
                                validMoves.add(spotToAdd);
                                break;
                            }
                            else
                            {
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

    public void restartCooldown()
    {
        cooldown = 2;
    }

    public void decreaseCooldown()
    {
        cooldown = cooldown - 1;
    }

    public void decreaseAmmo()
    {
        ammo = ammo - 1;
    }
}
//checkers
//landmine
