import java.util.ArrayList;
import java.util.List;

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

    //Hittar alla rutor som ligger runt en viss position och returnerar det som en lista.
    //Används av reveal() för att räkna minor runt en ruta
    public List<Square> getAdjacentSquares(int row, int column) {

       //Tom lista som fylls med grannar
        List<Square> adjacentSquares = new ArrayList<>();


        //Går igenom rutnätet 3x3 runt positionen.
        //r går igenom raden ovanför, samma och den under
        //c går igenom kolumnen till vänster, samma och den till höger
        for (int r = row - 1; r <= row + 1; r++) {
            for (int c = column - 1; c <= column + 1; c++) {
                if (r == row && c == column) {
                    //Så att den inte räknar sig själv som granne
                    continue;
                } else if (!isInside(r, c)) {
                    //Om rutan inte ligger på spelplanen hoppas den över
                    continue;
                } else {
                    //Rutan är en granne som uppfyller kraven och läggs till i listan
                    adjacentSquares.add(squares[r][c]);

                }
            }
        }
        return adjacentSquares;
    }

    //Kollar om en position faktiskt ligger på spelplanen
    //Både rad och kolumn måste vara minst 0 och mindre än antalet rader och kolumner
    //Private för att bara board ska använda metoden
    private boolean isInside(int row, int column) {
        if (row >= 0 && row < rows && column >= 0 && column < columns) {
            return true;
        }
        return false;
    }


}
