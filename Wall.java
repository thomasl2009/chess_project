import java.util.ArrayList;

public class Wall extends UnplayablePiece
{
    public Wall()
    {
        super("Wall");
    }
    
    public String toString()
    {
        return "XX";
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
