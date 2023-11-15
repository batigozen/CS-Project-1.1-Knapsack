import Backend.Game;
import Bots.DummyBot;
import javafx.application.Application;
import javafx.stage.Stage;
import java.util.Scanner;

public class App extends Application{
    
    public static void main(String[] args) {
        System.out.println("hi");
        launch(args);
    }

    Game game;
    @Override
    public void start(Stage stage) throws Exception {
        System.out.println("Choose among: Player, DummyBot,BasicBot");
        String input = new Scanner(System.in).nextLine();
        if(input.equalsIgnoreCase("player")||input.equalsIgnoreCase("p"))
            game = new Game(15,5);
        else
            game = new Game(input, 15,5);
      
        game.start();
        stage.setScene(game.getScene());
        stage.show();
    }
}
