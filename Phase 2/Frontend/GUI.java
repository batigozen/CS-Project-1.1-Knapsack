// package Frontend;
// /**
//  * @author Department of Data Science and Knowledge Engineering (DKE)
//  * @version 2022.0
//  */

// import javax.swing.*;
// import java.awt.*;
// import java.awt.geom.Rectangle2D;

// /**
//  * This class takes care of all the graphics to display a certain state.
//  * Initially, you do not need to modify (or event understand) this class in Phase 1. You will learn more about GUIs in Period 2, in the Introduction to Computer Science 2 course.
//  */
// public class GUI
// {
    
//     private int[][] state;
//     private int size;

    
//     /**
//      * Constructor for the GUI. Sets everything up
//      * @param x x position of the GUI
//      * @param y y position of the GUI
//      * @param _size size of the GUI
//      */
//     public GUI(int x, int y, int _size)
//     {
//         size = _size;
        

//         state = new int[x][y];
//         for (int i = 0; i < state.length; i++)
//         {
//             for (int j = 0; j < state[i].length; j++)
//             {
//                 state[i][j] = -1;
//             }
//         }
//     }

//     /**
//      * This function is called BY THE SYSTEM if required for a new frame, uses the state stored by the UI class.
//      */
//     public void paintComponent(Graphics g)
//     {
//         if(this.state == null)
//             return;
//         Graphics2D localGraphics2D = (Graphics2D) g;

//         localGraphics2D.setColor(Color.LIGHT_GRAY);
//         localGraphics2D.fill(getVisibleRect());

//         //draw lines
//         localGraphics2D.setColor(Color.GRAY);
//         for (int i = 0; i <= state.length; i++)
//         {
//             localGraphics2D.drawLine(i * size, 0, i * size, state[0].length * size);
//         }
//         for (int i = 0; i <= state[0].length; i++)
//         {
//             localGraphics2D.drawLine(0, i * size, state.length * size, i * size);
//         }

//         //draw blocks
//         for (int i = 0; i < state.length; i++)
//         {
//             for (int j = 0; j < state[0].length; j++)
//             {
//                 localGraphics2D.setColor(GetColorOfID(state[i][j]));
//                 localGraphics2D.fill(new Rectangle2D.Double(i * size + 1, j * size + 1, size - 1, size - 1));
//             }
//         }
        
//     }

//     /**
//      * Decodes the ID of a pentomino into a color
//      * @param i ID of the pentomino to be colored
//      * @return the color to represent the pentomino. It uses the class Color (more in ICS2 course in Period 2)
//      */
//     private Color GetColorOfID(int i)
//     {
//         if(i==0) {return Color.BLUE;}
//         else if(i==1) {return Color.ORANGE;}
//         else if(i==2) {return Color.CYAN;}
//         else if(i==3) {return Color.GREEN;}
//         else if(i==4) {return Color.MAGENTA;}
//         else if(i==5) {return Color.PINK;}
//         else if(i==6) {return Color.RED;}
//         else if(i==7) {return Color.YELLOW;}
//         else if(i==8) {return new Color(0, 0, 0);}
//         else if(i==9) {return new Color(0, 0, 100);}
//         else if(i==10) {return new Color(100, 0,0);}
//         else if(i==11) {return new Color(0, 100, 0);}
//         else if(i==20) {return Color.PINK;}
//         else {return Color.LIGHT_GRAY;}
//     }

//     /**
//      * This function should be called to update the displayed state (makes a copy)
//      * @param _state information about the new state of the GUI
//      */
//     public void setState(int[][] _state)
//     {
//         if(_state == null)
//             return;
//         for (int i = 0; i < state.length; i++)
//         {
//             for (int j = 0; j < state[i].length; j++)
//             {
//                 state[i][j] = _state[i][j];
//             }
//         }

//         //Tells the system a frame update is required
//         repaint();
//     }


//     public JFrame getWindow() {
//         return window;
//     }
// }

package Frontend;

import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
public class GUI extends MyScene {

    int size = 50;
    int[][] state;
    char nextPiece;
    int sizeHeight =46;
    int sizeWidth =52;
    public GUI(int width, int height) {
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
