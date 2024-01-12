package Phase3.MyFrontend;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.ScrollEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.transform.Rotate;
import javafx.scene.transform.Scale;

public class MyScene {

    private double mouseX, mouseY;
    Scene scene;
    public MyScene(){
        
        Box cube = initCube();

      
        BorderPane borderPane = new BorderPane();
        borderPane.setStyle("-fx-background-color: black; -fx-border-color: white; -fx-border-width: 2px; ");
        borderPane.setPrefWidth(250);

        
        ObservableList<String> options1 = FXCollections.observableArrayList( "Dancing Links","Genetic Algorithm" );
        ComboBox<String> botList = new ComboBox<>(options1);
        botList.setStyle("-fx-font-family: 'Helvetica'; -fx-font-size: 16; FontWieght.EXTRA_BOLD; ");
        botList.setValue("Which Algorithm?");

        ObservableList<String> options2 = FXCollections.observableArrayList( "Pentominos","Parcels" );
        ComboBox<String> shapeList = new ComboBox<>(options2);
        shapeList.setStyle("-fx-font-family: 'Helvetica'; -fx-font-size: 16; FontWieght.EXTRA_BOLD; ");
        shapeList.setValue("Which Shapes?");

        shapeList.setPrefWidth(200);
        botList.setPrefWidth(200);

        CheckBox checkBox = new CheckBox("Unlimited Amounts");
        checkBox.setTextFill(Color.WHITE);
 
        VBox vbox = new VBox(15); 
        vbox.getChildren().addAll(botList, shapeList,checkBox); 
        borderPane.setLeft(vbox);
        vbox.setTranslateY(100); vbox.setTranslateX(150);

        vbox.setPrefWidth(200);     
        vbox.setMinWidth(180); 
        vbox.setMaxWidth(180); 
        
        Label Title = new Label("KNAPSACK PROBLEM");
        borderPane.setRight(Title);
        Title.setTranslateX(-80);
        Title.setStyle("-fx-font-family: 'Helvetica Bold'; -fx-font-size: 25; -fx-text-fill: white; -fx-font-weight: bold; -fx-letter-spacing: 0.1em;");

        
        TextField valueField1 = new TextField();
        TextField valueField2 = new TextField();
        TextField valueField3 = new TextField();

        HBox valuesBoxes = new HBox(10); 
        valuesBoxes.getChildren().addAll(valueField1, valueField2, valueField3);
        valuesBoxes.setTranslateY(-200);

        borderPane.setBottom(valuesBoxes);

        TextField quantityField1 = new TextField();
        TextField quantityField2 = new TextField();
        TextField quantityField3 = new TextField();

        HBox quantityBoxes = new HBox(10); 
        quantityBoxes.getChildren().addAll(quantityField1, quantityField2, quantityField3);
        
        VBox variableBoxes = new VBox(30); 
        variableBoxes.getChildren().addAll(quantityBoxes, valuesBoxes);
        borderPane.setBottom(variableBoxes);
        variableBoxes.setTranslateY(-100);

        BorderPane mainLayout = new BorderPane();
        // mainLayout.setCenter(cube);
        mainLayout.setRight(borderPane);

        BackgroundFill backgroundFill = new BackgroundFill(Color.PURPLE, null, null);
        Background background = new Background(backgroundFill);
        mainLayout.setBackground(background);
  
        scene = new Scene(mainLayout, 1000, 700, Color.BLUEVIOLET);
        
        HBox buttonsEng = new HBox(100);
        Button but1 = new Button("Search");
        Button but2 = new Button("Stop");
        buttonsEng.getChildren().addAll(but1,but2);
        borderPane.getChildren().addAll(buttonsEng);
        buttonsEng.setTranslateY(630);
        buttonsEng.setTranslateX(100);
      
        buttonsEng.setPrefWidth(190);

     
        mousy(cube);

        
    }




    private void mousy(Box cube) {
        cube.setOnMousePressed(event -> {
            mouseX = event.getSceneX();
            mouseY = event.getSceneY();
        });

        cube.setOnMouseDragged(event -> {
            double deltaX = event.getSceneX() - mouseX;
            double deltaY = event.getSceneY() - mouseY;

            cube.getTransforms().add(new Rotate(deltaX, Rotate.Y_AXIS));
            cube.getTransforms().add(new Rotate(-deltaY, Rotate.X_AXIS));

            mouseX = event.getSceneX();
            mouseY = event.getSceneY();
        });

       
        cube.setOnScroll((ScrollEvent event) -> {
            double delta = event.getDeltaY();
            double scaleFactor = (delta > 0) ? 1.1 : 0.9;

            cube.getTransforms().add(new Scale(scaleFactor, scaleFactor, scaleFactor, cube.getTranslateX(), cube.getTranslateY(), cube.getTranslateZ()));
        });
    }




    private Box initCube() {
        Box cube = new Box(165, 25, 40);
        cube.setTranslateX(20);
        cube.setTranslateY(10);
        cube.setTranslateZ(90);

        Scale scale = new Scale(3.0, 3.0, 3.0); 
        cube.getTransforms().add(scale);

        PhongMaterial material = new PhongMaterial();
        material.setDiffuseColor(Color.BLUE); 
        material.setSpecularColor(Color.rgb(200, 200, 200)); 
        material.setDiffuseColor(new Color(0, 0, 1, 0.5));
       
        DropShadow dropShadow = new DropShadow();
        cube.setEffect(dropShadow);

        cube.setMaterial(material);
        return cube;
    }



    
    public Scene getScene() {
        return scene;
    }
}
