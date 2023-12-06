
import Bots.GABot.BotTrainer;
import Frontend.IntroScene;
import  GeneticAlgorithm.GA;
import javafx.application.Application;
import javafx.stage.Stage;




public class App extends Application {

    
    @Override
    public void start(Stage primaryStage) {

      
        
        IntroScene scene = new IntroScene(15,15, primaryStage);
        // GA g = new GA();
        // g.start();

        // BotTrainer trainer = new BotTrainer();
        // trainer.start();
        primaryStage.setTitle("Tetris Group 40");
        primaryStage.setScene(scene.getScene());
        primaryStage.show();
    }




 public static void main(String[] args) {
        launch(args);
       

    }    
}



