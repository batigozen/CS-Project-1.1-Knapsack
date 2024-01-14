package Phase3.MyFrontend;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Group;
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
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Rotate;
import javafx.scene.transform.Scale;

public class MyScene {

    private double mouseX, mouseY;
    Scene scene;
    BorderPane borderPane;
    BorderPane mainLayout;
    String algo;
    
    public MyScene(){
        
        group = new Group();
        

      
        borderPane = initBorderPane();


        initVBoxAlgo(); 
        initLabel();
        initVariableBoxes();
        initMainLayout();
        mainLayout.getChildren().add(group);
        scene = new Scene(mainLayout, 1000, 700, Color.BLUEVIOLET);
        
        initButtEng();

       
        mousy();

        
    }




    private void initButtEng() {
        HBox buttonsEng = new HBox(100);
        Button but1 = new Button("Search");
        Button but2 = new Button("Stop");
        buttonsEng.getChildren().addAll(but1,but2);
        borderPane.getChildren().addAll(buttonsEng);
        buttonsEng.setTranslateY(630);
        buttonsEng.setTranslateX(100);
      
        buttonsEng.setPrefWidth(190);


        but1.setOnAction(e -> {});
    }




    private void initMainLayout() {
        mainLayout = new BorderPane();
        
        mainLayout.setRight(borderPane);

        BackgroundFill backgroundFill = new BackgroundFill(Color.PURPLE, null, null);
        Background background = new Background(backgroundFill);
        mainLayout.setBackground(background);
    }




    private void initVariableBoxes() {
        VBox variableBoxes = new VBox(30); 
        HBox valuesBoxes = initValuesBoxes();
        HBox quantityBoxes = initQuantityBoxes();
        
        variableBoxes.getChildren().addAll(quantityBoxes, valuesBoxes);
       
        variableBoxes.setTranslateY(-100);
        borderPane.setBottom(variableBoxes);
        
    }




    private HBox initQuantityBoxes() {
        HBox quantityBoxes = new HBox(10); 
        TextField quantityField1 = new TextField();
        TextField quantityField2 = new TextField();
        TextField quantityField3 = new TextField();
        quantityBoxes.getChildren().addAll(quantityField1, quantityField2, quantityField3);
        return quantityBoxes;
    }




    private HBox initValuesBoxes() {
        HBox valuesBoxes = new HBox(10); 
        TextField valueField1 = new TextField();
        TextField valueField2 = new TextField();
        TextField valueField3 = new TextField();

        valuesBoxes.getChildren().addAll(valueField1, valueField2, valueField3);
        valuesBoxes.setTranslateY(-200);
        borderPane.setBottom(valuesBoxes);
        return valuesBoxes;
    }




    private void initLabel() {
        Label Title = new Label("KNAPSACK PROBLEM");
        
        Title.setTranslateX(-80);
        Title.setStyle("-fx-font-family: 'Helvetica Bold'; -fx-font-size: 25; -fx-text-fill: white; -fx-font-weight: bold; -fx-letter-spacing: 0.1em;");
        borderPane.setRight(Title);
        
    }




    private void initVBoxAlgo() {
        ComboBox<String> botList = initAlgoList();

        ComboBox<String> shapeList = initShapList();
        

        
        

        CheckBox checkBox = new CheckBox("Unlimited Amounts");
        checkBox.setTextFill(Color.WHITE);
        VBox vbox = new VBox(15); 
        vbox.getChildren().addAll(botList, shapeList,checkBox); 
       
        vbox.setTranslateY(100); vbox.setTranslateX(150);

        vbox.setPrefWidth(200);     
        vbox.setMinWidth(180); 
        vbox.setMaxWidth(180);
        borderPane.setLeft(vbox);
    
    }




    private ComboBox<String> initShapList() {
        ObservableList<String> options2 = FXCollections.observableArrayList( "Pentominos","Parcels" );
        ComboBox<String> shapeList = new ComboBox<>(options2);
        // shapeList.setStyle("-fx-font-family: 'Helvetica'; -fx-font-size: 16; FontWieght.EXTRA_BOLD; ");
        shapeList.setValue("Which Shapes?");
        shapeList.setPrefWidth(200);
        return shapeList;
    }




    private ComboBox<String> initAlgoList() {
        ObservableList<String> options1 = FXCollections.observableArrayList( "Dancing Links","Genetic Algorithm" );
        ComboBox<String> botList = new ComboBox<>(options1);
        // botList.setStyle("-fx-font-family: 'Helvetica'; -fx-font-size: 16; FontWieght.EXTRA_BOLD; ");
        botList.setValue("Which Algorithm?");
        botList.setPrefWidth(200);
        return botList;
    }




    private BorderPane initBorderPane() {
        BorderPane borderPane = new BorderPane();
        borderPane.setStyle("-fx-background-color: black; -fx-border-color: white; -fx-border-width: 2px; ");
        borderPane.setPrefWidth(250);
        return borderPane;
    }




    private void mousy() {
        group.setOnMousePressed(event -> {
            mouseX = event.getSceneX();
            mouseY = event.getSceneY();
        });

        group.setOnMouseDragged(event -> {
            double deltaX = event.getSceneX() - mouseX;
            double deltaY = event.getSceneY() - mouseY;

            group.getTransforms().add(new Rotate(deltaX, Rotate.Y_AXIS));
            group.getTransforms().add(new Rotate(-deltaY, Rotate.X_AXIS));

            mouseX = event.getSceneX();
            mouseY = event.getSceneY();
        });

       
        group.setOnScroll((ScrollEvent event) -> {
            double delta = event.getDeltaY();
            double scaleFactor = (delta > 0) ? 1.1 : 0.9;

            group.getTransforms().add(new Scale(scaleFactor, scaleFactor, scaleFactor, group.getTranslateX(), group.getTranslateY(), group.getTranslateZ()));
        });
    }


    Group group;
    int size = 20;
    public void initCube(int[][][] container) {
        group = new Group();
        for (int i = 0; i < container.length; i++) {
            for (int j = 0; j < container[0].length; j++) {
                for (int k = 0; k < container[0][0].length; k++) {
                    if(container[i][j][k] == 0) continue;
                    Box box = new Box(size,size,size);
                    box.setTranslateX(i * size);
                    box.setTranslateY(j * size );
                    box.setTranslateZ(k * size);
                    PhongMaterial material = new PhongMaterial();
                    material.setDiffuseColor(Color.BLUE); 
                    material.setSpecularColor(Color.rgb(200, 200, 200)); 
                    material.setDiffuseColor(new Color(0, 0, 1, 0.5));
                    box.setMaterial(material);

                    group.getChildren().add(box);
                }
            }
        }

        
        
        group.setTranslateX(20);
        group.setTranslateY(10);
        group.setTranslateZ(90);

        Scale scale = new Scale(3.0, 3.0, 3.0); 
        group.getTransforms().add(scale);

        
        DropShadow dropShadow = new DropShadow();
        group.setEffect(dropShadow);

        
    }



    
    public Scene getScene() {
        return scene;
    }
}
