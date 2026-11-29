import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

//JavaFX. Det spelaren faktiskt ser och klickar på
//Har ingen egen spellogik, den ligger i Board och Square
public class MineSweeperApp extends Application {

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        Scene scene = new Scene(root, 400, 400);

        stage.setTitle("MineSweeper");
        stage.setScene(scene);
        stage.show();
    }


    public static void main(String[] args) {
        launch(args);
    }

}
