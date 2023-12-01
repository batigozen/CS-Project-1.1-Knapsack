package Phase3.MyFrontend;

import java.util.Random;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;

public class MyGUI {
    
    int[][][] container;
    int depth,  rows ,  col ;
    SmartGroup group;
    int size = 50;
    int fix = 2;
    public MyGUI(int depth, int rows , int col){
        this.depth = depth;
        this.rows  = rows;
        this.col   = col;

        container = new int[depth][rows][col];
        emptyContainer();

        group = new SmartGroup();

        group.setTranslateX(200);
        group.setTranslateY(200);
        group.setTranslateZ(-50);
    }

    void emptyContainer(){
        for (int i = 0; i < container.length; i++) 
            for (int j = 0; j < container[0].length; j++) 
                for(int k= 0;k<container[i][j].length;k++)
                    container[i][j][k] = -1;
            
        
    }

     void randomValues(){
        for (int i = 0; i < container.length; i++) 
            for (int j = 0; j < container[0].length; j++) 
                for(int k= 0;k<container[i][j].length;k++)
                    container[i][j][k] = new Random().nextInt(12);
            
        
    }

    public void setContainer(int[][][] container) {
        for (int i = 0; i < container.length; i++) 
            for (int j = 0; j < container[0].length; j++) 
                for(int k= 0;k<container[i][j].length;k++){
                    this.container[i][j][k] = new Random().nextInt(12);}

        draw();
    }

    void draw(){
        group.getChildren().clear();
        for (int i = 0; i < container.length; i++) {
            for (int j = 0; j < container[i].length; j++) {
                for(int k= 0;k < container[i][j].length; k++)  {
                    Box box = new Box(size-fix,size-fix,size-fix);
                    box.setTranslateX( i * size);
                    box.setTranslateY( j * size);
                    box.setTranslateZ( k * size);
                    box.setMaterial(new PhongMaterial(getColorOfID(container[i][j][k])));
                    group.getChildren().add(box);
                }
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


    public SmartGroup getGroup() {
        return group;
    }
}
