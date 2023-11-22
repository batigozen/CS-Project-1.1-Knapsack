package Frontend;

import javafx.scene.control.Button;
import javafx.scene.control.ContextMenu;

import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import Backend.Game;

public class IntroScene extends MyScene {

    Stage stage;
    int realWidth;
    int realHeight;
    Image logoImage;
    ImageView logoView;

    
    String bot ="p";

    public IntroScene(int width, int height,Stage stage) {
        super(width, height);
        this.stage = stage; 
        this.realHeight = height*50;
        this.realWidth = width*50;
        
        
        drawScene();
        
    }

    private void logo() {
        logoImage = new Image("/Assetes/logo-no-background.png");
        logoView = new ImageView(logoImage);
        logoView.setScaleX(0.1);
        logoView.setScaleY(0.1);
        root.getChildren().add(logoView);
    }   

    private void backgound() {
        Image backgroundImage;
        ImageView backgoundView;
       
        backgroundImage = new Image("/Assetes/background.jpeg");
        backgoundView = new ImageView(backgroundImage);
        backgoundView.setTranslateX(7*50);
        backgoundView.setTranslateY(7*50);
        backgoundView.setScaleX(3.5);
        backgoundView.setScaleY(7);
        root.getChildren().add(backgoundView);
    }   

    @Override
    public void drawScene() {
        backgound();
        logo();
        startButton();
        statisticButton();
        bots();
        levelButton();
        //sets stage default full screen
//         stage.setFullScreen(true);
//         stage.setFullScreenExitHint("YOU CAN'T ESCAPE");
// //if I want to change the key needed to press to escape full screen
//         stage.setFullScreenExitKeyCombination(KeyCombination.valueOf("e"));


    }

    

    private void startButton() {
        Button startButton = new Button("START GAME");
        startButton.setPrefSize(300, 150);
            startButton.setOnAction(event -> {
                // Create the new scene (e.g., a new game level or a settings menu)
                MyScene gameScene = new GameScene(width, height);
                
                if(bot.equals("p"))
                    Game game = new Game(15,5,gameScene);
                else
                    Game game = new Game(bot,15,5,gameScene);
                stage.setScene(gameScene.getScene());
            });
        startButton.setTranslateX(500);
        startButton.setTranslateY(500);
        root.getChildren().add(startButton);
    }

    private void statisticButton() {
        Button statisticButton = new Button("Statistics");
        statisticButton.setPrefSize(100, 50);
        statisticButton.setOnAction(event->{
                
                
                StatisticsScene statisticScene = new StatisticsScene(15, 15);
                stage.setScene(statisticScene.getScene());
            });
            statisticButton.setTranslateX(150);
            statisticButton.setTranslateY(300);
        root.getChildren().add(statisticButton);
    }

    private void bots(){
        ContextMenu menu = new ContextMenu();
        MenuItem level1 = new MenuItem("Player");
        MenuItem level2 = new MenuItem("Bot 1");
        MenuItem level3 = new MenuItem("Bot 2");
        menu.getItems().addAll(level1,level2,level3);
        level1.setOnAction(e -> bot = "p");
        level2.setOnAction(e -> bot = "d");
        level3.setOnAction(e -> bot = "b");


        Button levelButtonBot = new Button("Level");
            levelButtonBot.setPrefSize(100, 50);
            levelButtonBot.setOnMouseClicked(e -> menu.show(levelButtonBot, e.getScreenX(), e.getScreenY()));
        
        levelButtonBot.setTranslateX(50);
        levelButtonBot.setTranslateY(50);
        root.getChildren().add(levelButtonBot);
    }
    


    private void levelButton() {
        //Context Menu as a Level menue to choose from
        ContextMenu levelList = new ContextMenu();
            MenuItem level1 = new MenuItem("Level1");
            MenuItem level2 = new MenuItem("Level2");
            MenuItem level3 = new MenuItem("Level3");
            levelList.getItems().addAll(level1,level2,level3);

        //Give the menue items an action
        level1.setOnAction(e -> System.out.println("Pussy, Level 1, really?"));
        level2.setOnAction(e -> System.out.println("Mid, you and the level"));
        level3.setOnAction(e -> System.out.println("Puh, that's gonna be though"));


        Button levelButtonDificulty = new Button("Level");
            levelButtonDificulty.setPrefSize(100, 50);
            levelButtonDificulty.setOnMouseClicked(e -> levelList.show(levelButtonDificulty, e.getScreenX(), e.getScreenY()));
        levelButtonDificulty.setTranslateX(100);
        levelButtonDificulty.setTranslateY(200);
               root.getChildren().add(levelButtonDificulty);
    }


//   public void exit (ActionEvent event){
//       Button exitButton = new Button("Exit");
//       exitButton.setPrefSize(100, 50);
//       exitButton.setTranslateX(200);
//       exitButton.setTranslateY(100);
//         Alert alert = new Alert(AlertType.CONFIRMATION);
//         alert.setTitle("Exiting");
//         alert.setHeaderText("You are about to exit Pentomino Tetris");
//         alert.setContentText("Do you really want to exit the game?");

//         if(alert.showAndWait().get() == ButtonType.OK){
//             stage = (Stage) OpeningPane.getScene().getWindow();
//             System.out.println("You succefully left the Game");
//             stage.close();
//         }
//     }


    public String getBot() {
        return bot;
    }
}
