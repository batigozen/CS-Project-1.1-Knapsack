import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class TetrisGameGUI extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("404-found Tetris Game");

        
        GridPane grid = new GridPane();
        int numRows = 7;
        int numColumns = 30;

        

        
        Button startButton = new Button("Start Game");
        startButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                
            }
        });

        
        grid.add(startButton, 0, numRows + 1);

        
        Scene scene = new Scene(grid);
        primaryStage.setScene(scene);

        primaryStage.show();
    }
}