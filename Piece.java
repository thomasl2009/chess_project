import java.util.ArrayList;

public abstract class Piece
{
    private String color;
    
    public Piece(String colorChoice)
    {
        color = colorChoice;
    }
    
    public abstract String toString();
    
    public String getColor()
    {
        return color;
    }
    
    public void setColor(String newColor)
    {
        color = newColor;
    }
    
    public abstract ArrayList<int[]> getValidCaptureMoves(Board checkBoard, int r, int c);
    public abstract ArrayList<int[]> getValidMoves(Board checkBoard, int r, int c);
}