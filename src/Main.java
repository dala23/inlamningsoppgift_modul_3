public class Main {
    public static void main(String[] args) {

        //Skapar en ny ruta på rad 2 kolumn 3
        Square square = new Square(2, 3);

        //Här ändras rutans värde om den har en mina eller om den är flaggad
        square.setMine(true);
        square.setFlagged(true);

        //Läser rutans position och om den har mina eller är flaggad
        System.out.println("Rad: " + square.getRow());
        System.out.println("Kolumn: " + square.getColumn());
        System.out.println("Innehåller mina: " + square.isMine());
        System.out.println("Flaggad: " + square.isFlagged());
    }
}