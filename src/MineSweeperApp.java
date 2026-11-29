import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

//JavaFX. Det spelaren faktiskt ser och klickar på
//Har ingen egen spellogik, den ligger i Board och Square
public class MineSweeperApp {

    @Override
    public void start(CompletionStage stage) {
        stage.setTitle("MineSweeper");
        stage.show();
    }


    public static void main(String[] args) {
        launch(args);
    }

}
