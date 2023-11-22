package Frontend;

import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
public class GameScene extends MyScene {

    int size = 50;
    int[][] state;
    char nextPiece;
    int sizeHeight =46;
    int sizeWidth =52;
    public GameScene(int width, int height) {
        super(width, height);
        state = new int[5][15];
        for (int i = 0; i < state.length; i++) {
            for (int j = 0; j < state[0].length; j++) {
                state[i][j] = -1;
            }
        }
        
        
    }

    @Override
    public void drawScene() {


        root.getChildren().clear();
        for (int i = 0; i <= state.length; i++)
        {
            Line l =new Line(i * size, 0, i * size, state[0].length * size);
            root.getChildren().add(l);
        }
        for (int i = 0; i <= state[0].length; i++)
        {
            Line l =new Line(0, i * size, state.length * size, i * size);
            root.getChildren().add(l);
        }
       for (int i = 0; i < state.length; i++)
        {
            for (int j = 0; j < state[0].length; j++)
            {
                if(state[i][j] == -1) continue;

                Rectangle r = new Rectangle(i * size + 1, j * size + 1, size - 1, size - 1);
                
                r.setFill(getColorOfID(state[i][j]));
                root.getChildren().add(r);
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
    
    
}
