import Backend.Game;
import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application{
    
    public static void main(String[] args) {
        System.out.println("hi");
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        Game game = new Game(15,5);
      
        game.start();
        stage.setScene(game.getScene());
        stage.show();
    }
}
