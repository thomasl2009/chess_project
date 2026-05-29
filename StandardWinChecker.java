public class StandardWinChecker extends WinChecker
{
    public String winCheck(Board checkBoard)
    {
        boolean whiteKing = false;
        boolean blackKing = false;
        for (int i = 0; i < checkBoard.getRows(); i++)
        {
            for (int y = 0; y < checkBoard.getColumns(); y++)
            {
                Piece currentPiece = checkBoard.getPiece(i,y);
                if ( currentPiece instanceof King && currentPiece.getColor().equals("White") )
                {
                    whiteKing = true;
                }
                else if ( currentPiece instanceof King && currentPiece.getColor().equals("Black") )
                {
                    blackKing = true;
                }
            }
        }
        
        if ( whiteKing != blackKing)
        {
            if ( whiteKing = true)
            {
                return "white";
            }
            else
            {
                return "black";
            }
        }
        return "nobody";
    }
}