package Frontend;

import Backend.Logic;
import Backend.Game;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import javafx.scene.text.Font;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
public class GameScene extends MyScene {
    
    Button pause;
    boolean paused;
    int size = 50;
    int[][] state;
    char nextPiece;
    int sizeHeight =46;
    int sizeWidth =52;
    Group gameBoard;
    Game game;
    Stage stage;
    public GameScene(int width, int height,Stage stage) {
        super(width, height);
        this.stage = stage;
        state = new int[5][15];
        for (int i = 0; i < state.length; i++) {
            for (int j = 0; j < state[0].length; j++) {
                state[i][j] = -1;
            }
        }
        gameBoard = new Group();
        root.getChildren().add(gameBoard);

        pause = new Button();
        pause.setScaleX(2);
        pause.setScaleY(2);
        pause.setTranslateX(600);
        pause.setTranslateY(600);
        root.getChildren().add(pause);
        pause.setOnAction(e->{
            // if(game!=null) {
            //     if(!paused) {game.stop();paused = true;} 
            //     else {game.start();paused = false;}
            // }
            
                stage.setScene(new IntroScene(width, height, stage).getScene());
        });
    }

    @Override
    public void drawScene() {
        gameBoard.getChildren().clear();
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
                 infoBox.setFill(Color.TRANSPARENT);
                 infoBox.setStroke(Color.BLACK);
                gameBoard.getChildren().add(infoBox);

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
        
            
            }
        }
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
    
}
