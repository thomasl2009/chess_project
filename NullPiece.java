import java.util.ArrayList;

public class NullPiece extends UnplayablePiece
{
    public NullPiece()
    {
        super("Null");
    }
    
    public String toString()
    {
        return "  ";
    }
    
    public ArrayList<int[]> getValidCaptureMoves(Board checkBoard, int r, int c)
    {
        return null;
    };
    
    public ArrayList<int[]> getValidMoves(Board checkBoard, int r, int c)
    {
        return null;
    }
}