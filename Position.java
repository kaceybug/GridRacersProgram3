
public class Position {

    /** Row coordinate for a track/weight position */
    private int row;

    /** Column coordinate for a track/weight position */
    private int col;

    /** Constructor */
    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    /** Get / Set Methods */
    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public void setCol(int col) {
        this.col = col;
    }
}
