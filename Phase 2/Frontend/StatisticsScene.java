package Frontend;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.layout.Background;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderImage;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;


public class StatisticsScene extends MyScene {
    ListView<String> list;
    Stage stage;
    public StatisticsScene(int width, int height, Stage stage) {
        super(width, height);
        this.stage = stage;
        drawScene();
        stage.setResizable(false);
        
    }





    @Override
    public void drawScene() {
        File file = new File("Players.txt");
        list=new ListView<>();
        list.setTranslateY(23);
        root.getChildren().add(list);
        try {
            Scanner scanner = new Scanner(file);
            
            
            while (scanner.hasNextLine()) {
                
                list.getItems().add(scanner.nextLine());
            }
                    
                
                
                
            scanner.close();
            
            
        } catch (FileNotFoundException e) {
            System.out.println("errrrror");
        }
        
        Rectangle r = new Rectangle(300,25);
        r.setFill(Color.BLACK);
        Button menuBar = new Button("Back");
      
        
        menuBar.setTranslateX(100);
        menuBar.setBackground(Background.fill(Color.BLUE));
        menuBar.setOnMouseClicked(e -> {stage.setScene(new IntroScene(15, 15, stage).getScene());});
        
        root.getChildren().add(r);
        root.getChildren().add(menuBar);
        
    }
}

