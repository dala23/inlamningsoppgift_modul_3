//Själva spelplanen där alla rutor ska finnas
public class Board {

    private Square[][] squares;
    private int rows;
    private int columns;
    private int mineCount;

    //Skapar spelplanen med en konstruktor istället så behöver den inte alltid vara 9x9.
    public Board(int rows, int columns, int mineCount) {
        this.rows = rows;
        this.columns = columns;
        this.mineCount = mineCount;

        //Skapar arrayen som bara har tomma platser tills createSquares fyller den
        squares = new Square[rows][columns];
        createSquares();
    }

    //Metod som skapar en ny square på varje plats på spelplanen. Den första loopen väljer en rad.
    //Den andra går igenom alla kolumner på den raden. Först fylls rad 0, sedan rad 1 osv.
    private void createSquares() {
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                squares[row][column] = new Square(row, column);
            }
        }
    }

    public Square getSquare(int row, int column) {
        return squares[row][column];
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }


}
