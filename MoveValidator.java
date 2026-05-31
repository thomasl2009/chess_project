import java.util.Arrays;

public class MoveValidator
{
    public boolean validateMove(Board checkBoard, int[] moveInfo, String turn)
    {
        Piece chosenPiece = checkBoard.getPiece(moveInfo[0],moveInfo[1]);
        if ( !(chosenPiece instanceof NullPiece) && chosenPiece.getColor().equals(turn) ) //Checks if a valid piece has been chosen (not null and correct color)
        {
            System.out.println("Valid piece chosen");
            System.out.println("The valid locations for this piece are: " + chosenPiece.getValidMoves(checkBoard, moveInfo[0], moveInfo[1])); 
            if ( chosenPiece instanceof FirstMovePlayablePiece )
            {
                System.out.println("yes first " + ((FirstMovePlayablePiece)(chosenPiece)).getHasMoved());
                if ( !(((FirstMovePlayablePiece)(chosenPiece)).getHasMoved()) ) //king castling won't work past this checkpoint, remember to debug from here when come back
                {
                    System.out.println("yes 1 in first");
                    for ( int[] spot : ((FirstMovePlayablePiece)(chosenPiece)).getValidFirstMoves(checkBoard, moveInfo[0], moveInfo[1]) ) //Loops through each valid non-capturing move of this piece
                    {
                        Piece otherPiece = checkBoard.getPiece(spot[0],spot[1]);
                        if ( spot[0] == moveInfo[2] && spot[1] == moveInfo[3] && otherPiece instanceof NullPiece )
                        {
                            System.out.println("yes 2 in first");
                            System.out.println("First move possible for piece");
                            return true;
                        }
                    }
                }
            }
            for ( int[] spot : chosenPiece.getValidCaptureMoves(checkBoard, moveInfo[0], moveInfo[1]) ) //Loops through each valid non-capturing move of this piece
            {
                Piece otherPiece = checkBoard.getPiece(spot[0],spot[1]);
                if ( spot[0] == moveInfo[2] && spot[1] == moveInfo[3] )
                {
                    System.out.println("Capturing move possible for piece");
                    String pieceColor = chosenPiece.getColor();
                    if ( !(otherPiece instanceof NullPiece) && !(otherPiece instanceof Wall) && !(otherPiece.getColor().equals(pieceColor)))
                    {
                        System.out.println("Valid capturing move");
                        return true;
                    }
                }
            }
            if (chosenPiece instanceof Bird)
            {
                for ( int[] spot : chosenPiece.getValidMoves(checkBoard, moveInfo[0], moveInfo[1]) ) //Loops through each valid non-capturing move of this piece
                {
                    Piece otherPiece = checkBoard.getPiece(spot[0],spot[1]);
                    if ( spot[0] == moveInfo[2] && spot[1] == moveInfo[3] )
                    {
                        System.out.println("Move possible for piece");
                        String pieceColor = chosenPiece.getColor();
                        if ( otherPiece instanceof NullPiece || otherPiece instanceof Wall)
                        {
                            System.out.println("Valid move into empty space");
                            return true;
                        }
                        else
                        {
                            System.out.println("There is a piece there, you cannot move like that");
                            return false; //This is why non-capturing moves must be checked second. Just in case a piece where moving is singular (capturing and move are the same), we can't block their movement with this return.
                        }
                    }
                }
            }
            for ( int[] spot : chosenPiece.getValidMoves(checkBoard, moveInfo[0], moveInfo[1]) ) //Loops through each valid non-capturing move of this piece
            {
                Piece otherPiece = checkBoard.getPiece(spot[0],spot[1]);
                if ( spot[0] == moveInfo[2] && spot[1] == moveInfo[3] )
                {
                    System.out.println("Move possible for piece");
                    String pieceColor = chosenPiece.getColor();
                    if ( otherPiece instanceof NullPiece )
                    {
                        System.out.println("Valid move into empty space");
                        return true;
                    }
                    else
                    {
                        System.out.println("There is a piece there, you cannot move like that");
                        return false; //This is why non-capturing moves must be checked second. Just in case a piece where moving is singular (capturing and move are the same), we can't block their movement with this return.
                    }
                }
            }
            System.out.println("Move not found in valid locations.");
            return false;
        }
        else
        {
            System.out.println("You cannot select that spot: " + Arrays.toString(moveInfo));
        }
        return false;
    }
}