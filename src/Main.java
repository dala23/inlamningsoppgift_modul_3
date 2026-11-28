public class Main {
    public static void main(String[] args) {

        //Skapar spelplanen med 9 rader, 9 kolumner. Bestämmer att det ska finnas 10 minor.
        //placerar inga minor.
        Board board = new Board(9, 9, 10);

        //test för att räkna grannar för rutor på olika platsen
        //sice() returnerar hur många square som ligger i listan Square
        //Dvs hur många grannar rutan har
        System.out.println("Hörn (0,0): " + board.getAdjacentSquares(0, 0).size());
        System.out.println("Kant (0,4): " + board.getAdjacentSquares(0, 4).size());
        System.out.println("Mitten (4,4): " + board.getAdjacentSquares(4, 4).size());
        System.out.println("Hörn (8,8): " + board.getAdjacentSquares(8, 8).size());
    }
}