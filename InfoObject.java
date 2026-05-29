
public class InfoObject
{
    private int turn;
    private Board board;
    private int id;
    private String gameType;
    private String tagline;

    public InfoObject(int[][] b, int i, String game, String tag)
    {
        board = Game.gameSetup();
        id = i;
        gameType = game;
        tagline = tag;
    }

    public int getRows()
    {
        return board.getRows();
    }
    
    public void setRows(int newRows)
    {
        board.setRows(newRows);
    }
    
    public int getColumns()
    {
        return board.getColumns();
    }
    
    public void setColumns(int newColumns)
    {
        board.setColumns(newColumns);
    }

    
    public void placePiece(int r, int c, Piece p)
    {
        board.placePiece(r, c, p);
    }
    
    public Piece getPiece(int r, int c)
    {
        return board.getPiece(r, c);
    }
    
    public boolean spotInGrid(int r, int c)
    {
        return board.spotInGrid(r, c);
    }
    
    public void movePiece(int[] moveData)
    {
        board.movePiece(moveData);
    }
    
    public String getTag()
    {
        return tagline;
    }

    public void setTurn(int t)
    {
        turn = t;
    }

    public int getTurn()
    {
        return turn;
    }

    public int getId()
    {
        return id;
    }
    
    public String toString()
    {
        return ""+id;
    }
}
