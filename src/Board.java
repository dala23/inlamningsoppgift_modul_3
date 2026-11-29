import java.util.ArrayList;
import java.util.List;
import java.util.Random;

//Själva spelplanen där alla rutor ska finnas
public class Board {

    private Square[][] squares;
    private int rows;
    private int columns;
    private int mineCount;
    //Slumptalsgenerator för placering av minor
    private Random random = new Random();
    //Ny boolean för att sätta true att minor har placerats efter första klicket
    private boolean minesPlaced = false;
    //Ny boolean för att visa game over om spelaren klickar på en mina
    private boolean gameOver = false;
    //Ny int antal flaggor som spelaren har placerat ut
    private int flagCount = 0;
    //Ny boolean som är true när alla säkra rutor är öppnade
    private boolean gameWon = false;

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

    //Placerar rätt antal minor på random platser på spelplanen
    //Safeguard för att första rutan som klickas aldrig är en mina
    private void placeMines(int safeRow, int safeColumn) {

        int placedMines = 0;
        //While istället för for då antal försök är okänt
        while (placedMines < mineCount) {
            int row = random.nextInt(rows);
            int column = random.nextInt(columns);
            Square square = squares[row][column];

            if (square.isMine()) {
                //Om rutan redan har en mina försöker igen
                continue;
            } else if (row == safeRow && column == safeColumn) {
                //Om det klickas på första rutan igen (safeRow, safeColumn) försöker igen
                continue;
            } else {
                //Rutan godkänd. Lägger till en mina till placedMines
                square.setMine(true);
                placedMines++;
            }
        }
        calculateNearbyMines();
    }

    //Räknare för varje ruta hur många av grannarna som innehåller en mina
    private void calculateNearbyMines() {
        //Går igenom alla rutor på spelplanen rad efter rad
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                //Nollställs för varje ruta
                int count = 0;

                //Går igenom rutans grannar och räknar minor
                for (Square adjacent : getAdjacentSquares(row, column)) {
                    if (adjacent.isMine()) {
                        count++;
                    }
                }

                //Alla grannar räknade. Sparar hur många grannar som är minor
                squares[row][column].setNearbyMines(count);
            }
        }
    }

    //Öppnar rutan spelaren klickade på
    public void openSquare(int row, int column) {
        Square square = squares[row][column];

        //Inget händer om spelet är slut ELLER rutan är flaggad
        if (gameOver || gameWon || square.isFlagged()) {
            return;
        }

        //Om det inte placerats minor redan, placera minor och sätt true.
        //Sker vid första klicket. Denna ruta blir även safe från att ha en mina
        if (!minesPlaced) {
            placeMines(row, column);
            minesPlaced = true;
        }

        //Game over om man klickar på en mina
        if (square.isMine()) {
            square.setRevealed(true);
            gameOver = true;
            return;
        }
        //Öppnar och visar rutan och grannarna om den är tom
        reveal(square);
        checkWin();
    }

    //Returnerar Game Over om gameOver är sant
    public boolean isGameOver() {
        return gameOver;
    }

    //Metoden för att öppna rutan om den har 0 minor runt sig
    //Öppnar också grannarna som kan fortsätta att öppna sina respektive grannar
    public void reveal(Square square) {
        if (square.isRevealed() || square.isFlagged()) {
            return;
        }
        square.setRevealed(true);
        if (square.getNearbyMines() == 0) {
            List<Square> adjacentSquares =
                    getAdjacentSquares(square.getRow(), square.getColumn());

            for (Square adjacent : adjacentSquares) {
                reveal(adjacent);

            }
        }
    }

    //Sätter eller tar bort en flagga på en rutan som inte är revealed
    public void toggleFlag(int rows, int column) {
        Square square = squares[rows][column];


        //Öppnade rutor kan inte flaggas och inget händer om det är game over
        if (gameOver || gameWon || square.isRevealed()) {
            return;
        }

        if (square.isFlagged()) {
            square.setFlagged(false);
            flagCount--;
        } else {
            square.setFlagged(true);
            flagCount++;
        }
    }

    //Miniräknare för att visa antal minor minus antal flaggor
    public int getRemainingMines() {
        return mineCount - flagCount;
    }

    //Condition för att vinna spelet. Vinner när alla rutor utan minor är öppnade
    private void checkWin() {
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                Square square = squares[row][column];
                //Finns det en säker ruta kvar fortsätter spelet
                if (!square.isMine() && !square.isRevealed()) {
                    return;
                }
            }
        }
        //Annars är spelet vinnet
        gameWon = true;
    }

    public boolean hasWon() {
        return gameWon;
    }

}
