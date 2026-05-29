import java.util.ArrayList;

public abstract class PlayablePiece extends Piece
{
    private String color;
    private boolean isKing;
    
    public PlayablePiece(String colorChoice, boolean king)
    {
        super(colorChoice);
        isKing = king;
    }
}