import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.HBox;

public class MineSweeperApp extends Application {

    private static final int ROWS = 9;
    private static final int COLUMNS = 9;
    private static final int MINES = 10;

    private Board board;
    private Button[][] buttons;
    private GridPane gridPane;
    private Label mineCounterLabel;
    private Label statusLabel;

    @Override
    public void start(Stage stage) {
        board = new Board(ROWS, COLUMNS, MINES);
        gridPane = new GridPane();
        createButtons();

        BorderPane root = new BorderPane();
        root.setCenter(gridPane);

        mineCounterLabel = new Label();
        statusLabel = new Label();

        Button newGameButton = new Button("Nytt Spel");
        newGameButton.setOnAction(event -> newGame());

        HBox topBar = new HBox(10, mineCounterLabel, newGameButton, statusLabel);
        root.setTop(topBar);
        updateMineCounter();

        Scene scene = new Scene(root);
        stage.setTitle("MineSweeper");
        stage.setScene(scene);
        stage.show();
    }

    private void createButtons() {
        buttons = new Button[ROWS][COLUMNS];

        for (int row = 0; row < ROWS; row++) {
            for (int column = 0; column < COLUMNS; column++) {
                Button button = new Button();
                button.setPrefSize(40, 40);

                int clickedRow = row;
                int clickedColumn = column;
                button.setOnAction(event -> handleLeftClick(clickedRow, clickedColumn));
                button.setOnMouseClicked(event -> {
                    if (event.getButton() == MouseButton.SECONDARY) {
                        handleRightClick(clickedRow, clickedColumn);
                    }
                });

                gridPane.add(button, column, row);
                buttons[row][column] = button;
            }
        }
    }

    private void handleLeftClick(int row, int column) {
        board.openSquare(row, column);
        updateButtons();
        updateStatus();
    }

    private void handleRightClick(int row, int column) {
        board.toggleFlag(row, column);
        updateButtons();
        updateMineCounter();
    }

    private void updateMineCounter() {
        mineCounterLabel.setText("Minor: " + board.getRemainingMines());
    }

    private void updateStatus() {
        if (board.isGameOver()) {
            statusLabel.setText("Game Over! Du klickade på en mina.");
        } else if (board.hasWon()) {
            statusLabel.setText("Grattis! Du vann!");
        } else {
            statusLabel.setText("");
        }
    }

    private void newGame() {
        board = new Board(ROWS, COLUMNS, MINES);
        updateButtons();
        updateMineCounter();
        updateStatus();
    }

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
