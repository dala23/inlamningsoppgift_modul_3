import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Board {

    private Square[][] squares;
    private int rows;
    private int columns;
    private int mineCount;
    private Random random = new Random();
    private boolean minesPlaced = false;
    private boolean gameOver = false;
    private int flagCount = 0;
    private boolean gameWon = false;

    public Board(int rows, int columns, int mineCount) {
        this.rows = rows;
        this.columns = columns;
        this.mineCount = mineCount;

        squares = new Square[rows][columns];
        createSquares();
    }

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

    public List<Square> getAdjacentSquares(int row, int column) {

        List<Square> adjacentSquares = new ArrayList<>();


        for (int r = row - 1; r <= row + 1; r++) {
            for (int c = column - 1; c <= column + 1; c++) {
                if (r == row && c == column) {
                    continue;
                } else if (!isInside(r, c)) {
                    continue;
                } else {
                    adjacentSquares.add(squares[r][c]);

                }
            }
        }
        return adjacentSquares;
    }

    private boolean isInside(int row, int column) {
        if (row >= 0 && row < rows && column >= 0 && column < columns) {
            return true;
        }
        return false;
    }

    private void placeMines(int safeRow, int safeColumn) {

        int placedMines = 0;
        while (placedMines < mineCount) {
            int row = random.nextInt(rows);
            int column = random.nextInt(columns);
            Square square = squares[row][column];

            if (square.isMine()) {
                continue;
            } else if (row == safeRow && column == safeColumn) {
                continue;
            } else {
                square.setMine(true);
                placedMines++;
            }
        }
        calculateNearbyMines();
    }

    private void calculateNearbyMines() {
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                int count = 0;

                for (Square adjacent : getAdjacentSquares(row, column)) {
                    if (adjacent.isMine()) {
                        count++;
                    }
                }

                squares[row][column].setNearbyMines(count);
            }
        }
    }

    public void openSquare(int row, int column) {
        Square square = squares[row][column];

        if (gameOver || gameWon || square.isFlagged()) {
            return;
        }

        if (!minesPlaced) {
            placeMines(row, column);
            minesPlaced = true;
        }

        if (square.isMine()) {
            square.setRevealed(true);
            gameOver = true;
            return;
        }
        reveal(square);
        checkWin();
    }

    public boolean isGameOver() {
        return gameOver;
    }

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

    public void toggleFlag(int rows, int column) {
        Square square = squares[rows][column];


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

    public int getRemainingMines() {
        return mineCount - flagCount;
    }

    private void checkWin() {
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                Square square = squares[row][column];
                if (!square.isMine() && !square.isRevealed()) {
                    return;
                }
            }
        }
        gameWon = true;
    }

    public boolean hasWon() {
        return gameWon;
    }

}
