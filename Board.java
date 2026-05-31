import java.util.ArrayList; //ArrayList in case I want to change the board size later for new game modes

public class Board
{
    private ArrayList<ArrayList<Piece>> board;
    private int rows;
    private int columns;
    
    public Board(int r, int c)
    {
        rows = r;
        columns = c;
        board = new ArrayList<ArrayList<Piece>>();
        for (int i = 0; i < r; i++)
        {
            ArrayList<Piece> arrayToAdd = new ArrayList<Piece>();
            for( int y = 0; y < c; y++)
            {
                arrayToAdd.add(new NullPiece());
            }
            board.add(arrayToAdd);
        }
    }
    
    public int getRows()
    {
        return rows;
    }
    
    public void setRows(int newRows)
    {
        if (newRows > 0)
            rows = newRows;
    }
    
    public int getColumns()
    {
        return columns;
    }
    
    public void setColumns(int newColumns)
    {
        if (newColumns > 0)
            columns = newColumns;
    }
    
    public void placePiece(int r, int c, Piece p)
    {
        board.get(r).set(c, p);
    }
    
    public Piece getPiece(int r, int c)
    {
        return board.get(r).get(c);
    }
    
    public boolean spotInGrid(int r, int c)
    {
        if (r >= 0 && r < getRows() && c >= 0 && c < getColumns())
        {
            return true;
        }
        return false;
    }
    
    public void movePiece(int[] moveData)
    {
        int currentRow = moveData[0];
        int currentColumn = moveData[1];
        int desiredRow = moveData[2];
        int desiredColumn = moveData[3];
        Piece currentPiece = getPiece(currentRow, currentColumn);

        int colDiff = currentColumn-desiredColumn;
        if (currentPiece instanceof King && (Math.abs(colDiff) > 1))//checking for castle
        {
            System.out.println("Castling move detected");
            if (colDiff == -2)
            {
                board.get(currentRow).set(currentColumn, new NullPiece());//move king
                board.get(desiredRow).set(desiredColumn, currentPiece);
                
                Piece rookPiece = getPiece(currentRow, currentColumn+3);
                board.get(currentRow).set(currentColumn+3, new NullPiece());//move rook
                board.get(desiredRow).set(desiredColumn-1, rookPiece);
            }
            else if (colDiff == 2)
            {
                board.get(currentRow).set(currentColumn, new NullPiece());//move king
                board.get(desiredRow).set(desiredColumn, currentPiece);
                
                Piece rookPiece = getPiece(currentRow, currentColumn-4);
                board.get(currentRow).set(currentColumn-4, new NullPiece());//move rook
                board.get(desiredRow).set(desiredColumn+1, rookPiece);
            }
        }
        else if (currentPiece instanceof Hunter && board.get(desiredRow).get(desiredColumn) instanceof PlayablePiece && !(board.get(desiredRow).get(desiredColumn).getColor().equals(currentPiece.getColor()))) //checks if the hunter is capturing.
        {
            board.get(desiredRow).set(desiredColumn, new NullPiece()); //simply removes other piece
            ((Hunter)currentPiece).decreaseAmmo();
            ((Hunter)currentPiece).restartCooldown();
        }
        else
        {
            board.get(currentRow).set(currentColumn, new NullPiece());
            board.get(desiredRow).set(desiredColumn, currentPiece);
            if (currentPiece instanceof Hunter)
            {
                ((Hunter)currentPiece).decreaseCooldown(); //the hunter needs to move multiple times for him to be able to shoot
            }
        }
        if (board.get(desiredRow).get(desiredColumn) instanceof FirstMovePlayablePiece)
        {
            ((FirstMovePlayablePiece)(board.get(desiredRow).get(desiredColumn))).setHasMoved(true);
        }
        
        
    }
}