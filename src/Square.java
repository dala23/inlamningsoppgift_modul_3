//Själva rutan på spelplanen
public class Square {

    //Privata fält som andra klasser bara kan läsa och ändra via metoder
    private boolean mine;       //True om ruten har en mina
    private boolean revealed;   //True om har öppnats/klickats på
    private boolean flagged;    //True om spelaren har satt en flagga i rutan
    private int row;            //Raden rutan ligger på
    private int column;         //Kolumnen rutan ligger på
    private int nearbyMines;    //Hur månag minor som gränsar till rutan

    //Konstruktorn körs när en ny ruta skapas med new Square. Måste skapas med en rad och en kolumn
    //De andra fälten får standardvärden false och 0.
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
