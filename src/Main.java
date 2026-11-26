public class Main {
    public static void main(String[] args) {

        //Skapar spelplanen med 9 rader, 9 kolumner. Bestämmer att det ska finnas 10 minor.
        //placerar inga minor.
        Board board = new Board(9, 9, 10);

        Square middle = board.getSquare(2, 3);
        System.out.println("Rad: " + middle.getRow() + ", kolumn: " + middle.getColumn());

        Square corner = board.getSquare(8,8);
        System.out.println("Rad: " + corner.getRow() + ", kolumn: " + corner.getColumn());
    }
}