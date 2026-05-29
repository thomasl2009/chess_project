import java.util.ArrayList;

public abstract class FirstMovePlayablePiece extends PlayablePiece
{
    private String color;
    private boolean isKing;
    private boolean hasMoved;
    
    public FirstMovePlayablePiece(String colorChoice, boolean king)
    {
        super(colorChoice, king);
        hasMoved = false;
    }    
    
    public void setHasMoved(boolean changeHasMoved)
    {
        hasMoved = changeHasMoved;
    }  
    
    public boolean getHasMoved()
    {
        return hasMoved;
    }
    
    public abstract ArrayList<int[]> getValidFirstMoves(Board checkBoard, int r, int c);
}