package Frontend;

import  Backend.Game;
import  Backend.Logic;
import Testing.DataStorage;
// import Testing.testing;
import Utilities.Data;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import javafx.animation.Animation;
import javafx.animation.AnimationTimer;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import Testing.DataStorage;


public class GameScene extends MyScene {
    
private AudioPlayer audioPlayer;
private boolean isInitialized = false;
private Canvas nextPieceCanvas;
private Group nextPieceGroup;

    Stage stage;
    public static boolean paused = false;
    int size = 50;
    int[][] state;
    char nextPiece;
    int sizeHeight = 46;
    int sizeWidth = 52;
    Group gameBoard;
    String bot = "p";
    Game game;
    int level = 90;

    String name;
   // --------test----------


    static DataStorage dataStorage = new DataStorage();
    
    

    //--------test----------
    public GameScene(int width, int height, Stage stage,String name) {
        
        super(width, height);
        this.stage = stage;
        this.name = name;
        pause = new Button("Pause");
        quitButton = new Button("QUIT");
        repeatButton = new Button("REPEAT");
        goBackButton = new Button("BACK"); 
        background();
      

        if (!isInitialized) {
            initializePieces();
            isInitialized = true;
        }
     


        
        state = new int[5][15];
        for (int i = 0; i < state.length; i++) {
            for (int j = 0; j < state[0].length; j++) {
                state[i][j] = -1;
            }
        }
        gameBoard = new Group();
        root.getChildren().add(gameBoard);
        nextPieceGroup();
    }

    private void initializePieces(){
        pauseButton();
        goBackButton();
        restartButton();
        quitButton();
        music();
        animation();
    }


    @Override
    public void drawScene() {
        
        gameBoard.getChildren().clear();
        nextPieceGroup.getChildren().clear();
        for (int i = 0; i <= state.length; i++)
        {
            Line l =new Line(i * size, 0, i * size, state[0].length * size);
            gameBoard.getChildren().add(l);
        }
        for (int i = 0; i <= state[0].length; i++)
        {
            Line l =new Line(0, i * size, state.length * size, i * size);
            gameBoard.getChildren().add(l);
        }
       for (int i = 0; i < state.length; i++)
        {
            for (int j = 0; j < state[0].length; j++)
            {
                if(state[i][j] == -1) continue;

                Rectangle r = new Rectangle(i * size + 1, j * size + 1, size - 1, size - 1);
                
                r.setFill(getColorOfID(state[i][j]));
                gameBoard.getChildren().add(r);

                Rectangle infoBox = new Rectangle(350, 100, 300,400);
                infoBox.setFill(Color.WHITE);
                infoBox.setStroke(Color.WHITE);
                gameBoard.getChildren().add(infoBox);
    
      
        
            }
        }
        if(game!= null){
            Text scoreText = new Text("Score = " + game.getScore());
            scoreText.setFont(new Font(35)); 
            scoreText.setTranslateX(400); 
            scoreText.setTranslateY(150);
            gameBoard.getChildren().add(scoreText);  

            Text gameLevel = new Text("Level = " + game.getScore());
            scoreText.setFont(new Font(35)); 
            scoreText.setTranslateX(400); 
            scoreText.setTranslateY(140);
            gameBoard.getChildren().add(gameLevel);  


       
            char nextPiece = game.getNextPieceName(); 
            updateNextPieceDisplay(nextPiece);
        }
    }


    private void nextPieceGroup() {
        nextPieceGroup = new Group();
        nextPieceGroup.setTranslateX(420); 
        nextPieceGroup.setTranslateY(250); 
        root.getChildren().add(nextPieceGroup);
    }

    private Color getColorOfID(int i)
    {
        if(i==0) {return Color.BLUE;}
        else if(i==1) {return Color.ORANGE;}
        else if(i==2) {return Color.CYAN;}
        else if(i==3) {return Color.GREEN;}
        else if(i==4) {return Color.MAGENTA;}
        else if(i==5) {return Color.PINK;}
        else if(i==6) {return Color.RED;}
        else if(i==7) {return Color.YELLOW;}
        else if(i==8) {return Color.DARKKHAKI;}
        else if(i==9) {return Color.DARKMAGENTA;}
        else if(i==10) {return Color.SIENNA;}
        else if(i==11) {return Color.MISTYROSE;}
        else if(i==20) {return Color.PINK;}
        else {return Color.GRAY;}
    }

//--------testing--------


//--------testing--------
   
    public void setState(int[][] state) {
        if(state == null)
            return;
        for (int i = 0; i < this.state.length; i++)
        {
            for (int j = 0; j < this.state[i].length; j++)
            {
                this.state[i][j] = state[i][j];
            }
        }
        drawScene();
    }

    @Override
    public Scene getScene() {
        return super.getScene();
    }
    
    public void setGame(Game game) {
        this.game = game;
    }


    private void background() {
        Image backgroundImage;
        ImageView backgroundView;
       
        backgroundImage = new Image("/Assetes/tetriswallpaper.jpg");
        backgroundView = new ImageView(backgroundImage);
        backgroundView.setTranslateX(0);
        backgroundView.setTranslateY(0);
        backgroundView.setScaleX(1);
        backgroundView.setScaleY(1);
        root.getChildren().add(backgroundView);
    }   
Button quitButton;
        public void quitButton(){
        
        quitButton.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        quitButton.setBackground(new Background(new BackgroundFill(Color.GOLDENROD, new CornerRadii(5), Insets.EMPTY)));
        quitButton.setTextFill(Color.WHITE);
        quitButton.setScaleX(1.5);
        quitButton.setScaleY(1.5);
        quitButton.setTranslateX(550);
        quitButton.setTranslateY(600);
        disableFocus();
        root.getChildren().add(quitButton);
        quitButton.setOnAction(e -> {
        exit(stage);
        });
        }


        //private Button quitButton = new Button();
      
        public void exit (Stage stage){
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Exiting");
        alert.setHeaderText("You are about to exit Pentris");
        alert.setContentText("Do you really want to exit the game?");

        if(alert.showAndWait().get() == ButtonType.OK){
            System.out.println("You successfully left the Game");
            stage.close();
        }
    }


Button pause;
    public void pauseButton(){
        
        pause.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        pause.setBackground(new Background(new BackgroundFill(Color.RED, new CornerRadii(5), Insets.EMPTY)));
        pause.setTextFill(Color.WHITE);
        pause.setScaleX(1.5);
        pause.setScaleY(1.5);
        pause.setTranslateX(650);
        pause.setTranslateY(600);
        // Focus no
        disableFocus();

        root.getChildren().add(pause);
        pause.setOnAction(e->{
            if(game!=null) {
                if(!paused) {game.stop();paused = true;} 
                else {game.start();paused = false;}
            }
        });
    }

    

    public void music(){
        // String musicFile = "Phase 2/Assetes/LittleDoYouKnowCryBaby.mp3";
        // audioPlayer = new AudioPlayer(musicFile);
        // audioPlayer.play();
    }

    Button goBackButton;   
    public void goBackButton(){
        
        disableFocus();
        goBackButton.setOnAction(e -> {
            game.stop();
        IntroScene introScene = new IntroScene(15, 15, stage);  
        
        stage.setScene(introScene.getScene());
        });
        goBackButton.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        goBackButton.setBackground(new Background(new BackgroundFill(Color.ROSYBROWN, new CornerRadii(5), Insets.EMPTY)));
        goBackButton.setTextFill(Color.WHITE);
        goBackButton.setScaleX(1.5);
        goBackButton.setScaleY(1.5);
        goBackButton.setTranslateX(440);
        goBackButton.setTranslateY(600);
        root.getChildren().add(goBackButton);
    }
Button repeatButton;
    public void restartButton(){
        
        repeatButton.setOnAction(e -> {
            this.game.stop();
            GameScene gameScene = new GameScene(width, height, stage,name);
            Game game;
            if(bot.equals("p")){
                game = new Game(15,5,gameScene, level,name);
                gameScene.setGame(game);
            }
            else{
                game = new Game(bot,15,5,gameScene, level);
                gameScene.setGame(game);
            }
    
            stage.setScene(gameScene.getScene());
            game.start();
        });

        repeatButton.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        repeatButton.setBackground(new Background(new BackgroundFill(Color.GOLD, new CornerRadii(5), Insets.EMPTY)));
        repeatButton.setTextFill(Color.WHITE);
        repeatButton.setScaleX(1.5);
        repeatButton.setScaleY(1.5);
        repeatButton.setTranslateX(300);
        repeatButton.setTranslateY(600);
        disableFocus();
        root.getChildren().add(repeatButton);
    }


    private void updateNextPieceDisplay(char nextPiece) {

        int nextPieceID = Data.getID(nextPiece);
        int[][] shape = Data.getShape(nextPiece);
        double cellSize = 40; 

        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[i].length; j++) {
                if (shape[i][j] == 1) {
                    Rectangle rect = new Rectangle(i * cellSize, j * cellSize, cellSize, cellSize);
                    rect.setFill(getColorOfID(nextPieceID));
                    nextPieceGroup.getChildren().add(rect);
                }
            }
        }
    }

    private void disableFocus() {
        pause.setFocusTraversable(false);
        goBackButton.setFocusTraversable(false);
        quitButton.setFocusTraversable(false);
        repeatButton.setFocusTraversable(false);
    }

    private int currentImageIndex = 0;
    private int currentX = 500;
    private void animation(){
        ImageView imageView = new ImageView();
        root.getChildren().add(imageView);
        AnimationTimer timeline = new AnimationTimer() {

            @Override
            public void handle(long arg0) {
               if(currentX < 0) currentX =800;
                    if(currentImageIndex>=IMAGE_PATHS.length) currentImageIndex = 0;
                    // Load the next image
                    URL url;
                    try {
                        url = new File(IMAGE_PATHS[currentImageIndex]).toURI().toURL();
                         Image nextImage = new Image(url.toExternalForm());
                    imageView.setImage(nextImage); 
                    currentImageIndex = (currentImageIndex + 1) % IMAGE_PATHS.length;
                    imageView.setTranslateX(currentX);
                    currentX--;
                    } catch (MalformedURLException e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                    }
                   
                    
                    // Move to the next image index (looping back to the first image if needed)
                   
            }
        };
        
        timeline.start();
    }

    private static final String[] IMAGE_PATHS = {"Phase 2/Assetes/Sprite/sprite1.png",
                                                 "Phase 2/Assetes/Sprite/sprite2.png",
                                                 "Phase 2/Assetes/Sprite/sprite3.png",
                                                 "Phase 2/Assetes/Sprite/sprite4.png",
                                                 "Phase 2/Assetes/Sprite/sprite5.png",
                                                 "Phase 2/Assetes/Sprite/sprite6.png",
                                                 "Phase 2/Assetes/Sprite/sprite7.png",
                                                 "Phase 2/Assetes/Sprite/sprite8.png",
                                                 "Phase 2/Assetes/Sprite/sprite9.png",
                                                 "Phase 2/Assetes/Sprite/sprite10.png"
                                                  };
}
