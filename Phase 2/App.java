// import Backend.Game;
// import GeneticAlgorithm.GA;
// import Utilities.Data;
// import javafx.application.Application;
// import javafx.stage.Stage;
// import java.util.Scanner;

// public class App extends Application{
    
//     public static void main(String[] args) {
//         System.out.println("hi");
//         launch(args);
//     }

//     Game game;
//     @Override
//     public void start(Stage stage) throws Exception {
//         System.out.println("Choose among: Player, DummyBot,BasicBot");
//         String input = new Scanner(System.in).nextLine();
//         Character[] chars =  new Character[12];
//         for (int i = 0; i < chars.length; i++) {
//             chars[i] = Data.PENTLETTERS[i];
//         }
//         if(input.equalsIgnoreCase("player")||input.equalsIgnoreCase("p"))
//             game = new Game(15,5);
//         else
//             game = new Game(input, 15,5);
      
//         game.start();
//         stage.setScene(game.getScene());
//         // GA gA = new GA();
//         // gA.start();
        
//         stage.show();
//     }
// }



import javafx.application.Application;
import javafx.stage.Stage;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.Node;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import java.lang.ModuleLayer.Controller;
import java.text.Normalizer.Form;
import javafx.scene.Group;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Timer;
import java.util.TimerTask;

import Frontend.IntroScene;

import java.io.Reader;
import java.io.BufferedReader;
import java.io.IOException;


//import DataConstructor.PentominoDatabase;

public class App extends Application {

    //Test pentominoe in here, later I will read from the builder file
    int[][] T_SHAPE = {
        {1, 1, 1},
        {0, 1, 0},
        {0, 1, 0}
    };
    
   BorderPane playGame;

    @Override
    public void start(Stage primaryStage) {

        // Button startButton = getStartButton(primaryStage);
        // Button statisticButton = getStatisticButton(primaryStage);
        // Button pauseButton = getPauseButton(primaryStage);
        // Button levelButton = getLevelButton(); 
        // Button quitButton = getQuitButton();

        // VBox sidebarLeft = getSidebarLeft(pauseButton, quitButton);
        // VBox sidebarRight = getSidebarRight(levelButton);

        // GridPane tetrisGrid = new GridPane();
        // Canvas canvas = new Canvas();
        // tetrisGrid.setGridLinesVisible(true);

        // BorderPane root = new BorderPane();
        // root.setCenter(startButton);
        // root.setCenter(statisticButton);

        // playGame = new BorderPane();
        // playGame.setCenter(tetrisGrid); // Your Tetris grid
        // playGame.setLeft(sidebarLeft); // The sidebarLeft with buttons
        // playGame.setRight(sidebarRight);
        


        // drawPentomino(T_SHAPE, tetrisGrid);
        // GraphicsContext gc = canvas.getGraphicsContext2D();
        // tetrisGrid.getChildren().add(canvas);

        // buttonAdjustments(startButton, pauseButton, quitButton);

        //create new scene

        // Scene primaryScene = new Scene(root, 500, 1500);
        
        IntroScene scene = new IntroScene(15,15, primaryStage);
        primaryStage.setTitle("Tetris Group 40");
        primaryStage.setScene(scene.getScene());
        primaryStage.show();
    }




 public static void main(String[] args) {
        launch(args);
    }
}



