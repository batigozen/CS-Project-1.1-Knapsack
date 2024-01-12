package Phase3;

import Phase3.MyFrontend.MyScene;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main3 extends Application {
  
    private double mouseX, mouseY;

    
    @Override
    public void start(Stage primaryStage) throws Exception {
        
        MyScene myScene = new MyScene();
        Scene scene = myScene.getScene();
        primaryStage.setTitle("Knapsack Problem");
        primaryStage.setScene(scene);

     
        scene.setCamera(new javafx.scene.PerspectiveCamera());
        scene.getCamera().setTranslateZ(0);

        primaryStage.show();


    }


    
    public static void main(String[] args) {
        launch(args);
    }

}
