import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.scene.control.Button;

//JavaFX. Det spelaren faktiskt ser och klickar på
//Har ingen egen spellogik, den ligger i Board och Square
public class MineSweeperApp extends Application {

    //Spelets storlek och antal minor. Är final och kan inte ändras
    private static final int ROWS = 9;
    private static final int COLUMNS = 9;
    private static final int MINES = 10;

    //Spellogiken
    private Board board;
    //Lägger till en knapp per ruta på samma rad och kollumn som i Board
    private Button[][] buttons;
    //Layouten som placerar knapparna i ett rutnät
    private GridPane gridPane;

    @Override
    public void start(Stage stage) {
        board = new Board(ROWS, COLUMNS, MINES);
        gridPane = new GridPane();
        createButtons();

        //Lägger till ramen av spelplanen i mitten av skärmen
        BorderPane root = new BorderPane();
        root.setCenter(gridPane);

        //Ny Scene som får samma storlek som knapparna behöver
        Scene scene = new Scene(root);

        stage.setTitle("MineSweeper");
        stage.setScene(scene);
        stage.show();
    }

    //Metoden för att skapa knapparna som representerar en Square på Board
    private void createButtons() {
        buttons = new Button[ROWS][COLUMNS];

        //Går igenom varje rad och kollumn och skapar en button varje varv
        for (int row = 0; row < ROWS; row++) {
            for (int column = 0; column < COLUMNS; column++) {
                Button button = new Button();
                button.setPrefSize(40, 40);

                //Sparar den klickade knappens position i clickedRow och clickedColumn
                //De behåller värdet för just den knappen även om row och column ändras varje varv loopen körs
                int clickedRow = row;
                int clickedColumn = column;

                //Vad som händer när spelaren klickar med vänster musklick. Körs när klicket sker
                button.setOnAction(event -> handleLeftClick(clickedRow, clickedColumn));

                //Lägger till knapparna i rutnätet på skärmen
                gridPane.add(button, column, row);

                //Sparar knappen i arrayen. Då kan den hittas och ändras senare
                //Till exempel visa en siffra hur många grannar som finns runt den
                buttons[row][column] = button;

            }
        }
    }

    //Ändrade så att den körs vid vänsterklick och knapparna kan visa olika saker
    //Beroende på värdet de har från Board
    private void handleLeftClick(int row, int column) {
        board.openSquare(row, column);
        updateButtons();
    }

    //Går igenom alla rutor och får knapparna att visa rutans läge
    private void updateButtons() {
        for (int row = 0; row < ROWS; row++) {
            for (int column = 0; column < COLUMNS; column++) {
                updateButton(buttons[row][column], board.getSquare(row, column));
            }
        }
    }

    //Visar rutans läge på knappen
    private void updateButton(Button button, Square square) {
        boolean showMine = square.isMine() && (square.isRevealed() || board.isGameOver());
        if (showMine) {
            button.setText("*");
            button.setStyle("-fx-background-color: salmon;");
        } else if (square.isRevealed()) {
            int mines = square.getNearbyMines();
            button.setText(mines > 0 ? String.valueOf(mines) : "");
            button.setStyle("-fx-background-color: lightgray;");
        } else {
            button.setText("");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }

}
