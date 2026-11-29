import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.scene.control.Button;
//Nya importer
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.HBox;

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
    //Lägger till utskrift för miniräknaren
    private Label mineCounterLabel;
    //Ny Label visar Du vann eller Game over
    private Label statusLabel;

    @Override
    public void start(Stage stage) {
        board = new Board(ROWS, COLUMNS, MINES);
        gridPane = new GridPane();
        createButtons();

        //Lägger till ramen av spelplanen i mitten av skärmen
        BorderPane root = new BorderPane();
        root.setCenter(gridPane);
        //Lägger till miniräknaren i toppen av fönstret
        mineCounterLabel = new Label();
        statusLabel = new Label();
        Button newGameButton = new Button("Nytt Spel");
        newGameButton.setOnAction(event -> newGame());

        //Lägger till översta raden med miniräknaren, nytt spel och statustexten brevid varandra
        HBox topBar = new HBox(10, mineCounterLabel, newGameButton, statusLabel);
        root.setTop(topBar);
        updateMineCounter();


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
                //Lägger till vad som ska hända vid högerklick (flagga)
                button.setOnMouseClicked(event -> {
                    if (event.getButton() == MouseButton.SECONDARY) {
                        handleRightClick(clickedRow, clickedColumn);
                    }
                });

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
        updateStatus();
    }

    //Körs när spelaren högerklickar. Board sätter dit eller tar bort flaggan
    private void handleRightClick(int row, int column) {
        board.toggleFlag(row, column);
        updateButtons();
        updateMineCounter();
    }

    private void updateMineCounter() {
        mineCounterLabel.setText("Minor: " + board.getRemainingMines());
    }

    //Visar om spelet är vunnet eller förlorat
    private void updateStatus() {
        if (board.isGameOver()) {
            statusLabel.setText("Game Over! Du klickade på en mina.");
        } else if (board.hasWon()) {
            statusLabel.setText("Grattis! Du vann!");
        } else {
            statusLabel.setText("");
        }
    }

    //Knapp för att starta ett nytt spel
    private void newGame() {
        board = new Board(ROWS, COLUMNS, MINES);
        updateButtons();
        updateMineCounter();
        updateStatus();
    }

    //Visar en rutas status på knappen
    private void updateButton(Button button, Square square) {
        boolean showMine = square.isMine() && (square.isRevealed() || board.isGameOver());

        if (showMine) {
            button.setText("*");
            button.setStyle("-fx-background-color: salmon;");
        } else if (square.isRevealed()) {
            int mines = square.getNearbyMines();
            button.setText(mines > 0 ? String.valueOf(mines) : "");
            button.setStyle("-fx-background-color: lightgray;");
        } else if (square.isFlagged()) {
            button.setText("F");
            button.setStyle("");
        } else {
            button.setText("");
            button.setStyle("");
        }
    }

    private void updateButtons() {
        for (int row = 0; row < ROWS; row++) {
            for (int column = 0; column < COLUMNS; column++) {
                updateButton(buttons[row][column], board.getSquare(row, column));
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }

}
