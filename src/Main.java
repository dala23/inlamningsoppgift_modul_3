
public class Main {
    public static void main(String[] args) {

        //Skapar spelplanen med 9 rader, 9 kolumner. Bestämmer att det ska finnas 10 minor.
        Board board = new Board(9, 9, 10);
        //Ruta 4,4 simuleras som det första klicket. Kommer få safeRow och safeColumn
        board.placeMines(4, 4);

        //Skriver ut spelplanen med minor som text i konsolen
        //* är en mina och siffran är hur många minor som finns runt rutan
        for (int row = 0; row < board.getRows(); row++) {
            for (int column = 0; column < board.getColumns(); column++) {
                Square square = board.getSquare(row, column);

                if (square.isMine()) {
                    System.out.print("* ");
                } else {
                    System.out.print(square.getNearbyMines() + " ");
                }
            }
            //Bryter raden när alla kolumner är utskrivna
            System.out.println();
        }
    }
}