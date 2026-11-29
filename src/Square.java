public class Square {

    private boolean mine;
    private boolean revealed;
    private boolean flagged;
    private int row;
    private int column;
    private int nearbyMines;

    public Square(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public boolean isRevealed() {
        return revealed;
    }

    public boolean isMine() {
        return mine;
    }

    public boolean isFlagged() {
        return flagged;
    }

    public int getNearbyMines() {
        return nearbyMines;
    }

    public void setMine(boolean mine) {
        this.mine = mine;
    }

    public void setRevealed(boolean revealed) {
        this.revealed = revealed;
    }

    public void setFlagged(boolean flagged) {
        this.flagged = flagged;
    }

    public void setNearbyMines(int nearbyMines) {
        this.nearbyMines = nearbyMines;
    }
}
