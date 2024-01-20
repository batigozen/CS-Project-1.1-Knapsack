package Phase3.MyFrontend;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import Phase3.Data3D.MyData;
import Phase3.MyBackend.MySolvers.DLXSolver;
import Phase3.MyBackend.MySolvers.Greedy;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Point3D;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.transform.Rotate;
import javafx.scene.transform.Scale;

/**
 * Class representing the 3D knapsack problem visualization scene.
 */
public class MyScene {

    // Variables for mouse interaction
    private double mouseX, mouseY;
    // JavaFX scene and layout components
    Scene scene;
    BorderPane borderPane;
    BorderPane mainLayout;
    String algo;
    // Algorithm and shape selection variables
    private boolean dlxSelected = true;
    private String type = "Pe";
    Group group;
    int size = 20;

    // Groups for holding visual elements
    Group pentParcels;
    Group algoGroup;
    
    /**
     * Constructor to initialize the MyScene object.
     */
    public MyScene(){
        
        // Initialize visual components
        intGroup();
        pentParcels = new Group();
        algoGroup = new Group();
      
        borderPane = initBorderPane();


        // Initialize UI elements
        initVBoxAlgo(); 
        initLabel();
        
        initMainLayout();
        // Create the JavaFX scene
        scene = new Scene(mainLayout, 1000, 700, Color.BLUEVIOLET);
        
        // Initialize buttons and mouse interaction
        initButtEng();
        mousy();
    }

    /**
    * Initializes the 3D Group, setting its initial position and scaling.
    */
    private void intGroup() {
        // Create a new JavaFX Group for 3D visualization
        group = new Group();
        
        // Set initial translation (position) of the group along the X, Y, and Z axes
        group.setTranslateX(20);
        group.setTranslateY(10);
        group.setTranslateZ(90);
        
        // Apply scaling to the group using a Scale transform
        // This scales the group by a factor of 0.8 along the X, Y, and Z axes
        Scale scale = new Scale(0.8, 0.8, 0.8); 
        group.getTransforms().add(scale);
    }

    /**
    * Initializes the buttons and their actions in the graphical user interface.
    * This method sets up a "Search" button and defines its behavior when clicked.
    */
    private void initButtEng() {
        // Create a new JavaFX Group for organizing buttons
        Group buttonsEng = new Group();
        // Create a "Search" button
        Button but1 = new Button("Search");
        
        // Add the "Search" button to the buttonsEng group
        buttonsEng.getChildren().add(but1);
        // Add the buttonsEng group to the borderPane, placing it at specific coordinates
        borderPane.getChildren().addAll(buttonsEng);
        buttonsEng.setTranslateY(630);
        buttonsEng.setTranslateX(130);
        // Define the action to be performed when the "Search" button is clicked
        but1.setOnAction(e -> {
            // Check if the Dancing Links algorithm is selected
            if(dlxSelected){
                DLXSolver solver;
                // Choose the appropriate solver based on the selected shape type
                if(type.equals("P"))
                    solver = new DLXSolver(type,MyData.indecesParc);
                else
                    solver = new DLXSolver("Pe",MyData.indecesPent);
                // Solve the problem using the selected algorithm
                solver.solve();
                // Retrieve the best solution and initialize the 3D visualization
                int[][][] solution = solver.bestSolution();
                initCube(solution);
                // Print a message to indicate the completion of the search
                System.out.println("Finished");
                // Display additional information about the solution
                solver.getText();
            }
            else{
                // If the Greedy algorithm is selected, create a Greedy solver
                Greedy greedy = new Greedy(type);
                // Solve the problem using the Greedy algorithm
                greedy.solve();
                // Initialize the 3D visualization with the Greedy algorithm's solution
                initCube(greedy.getContainer().getField());
                // Print the total value of the solution obtained by the Greedy algorithm
                System.out.println(greedy.getContainer().totalValue());
            }
        });
    }




    /**
    * Initializes the main layout of the graphical user interface.
    * This method sets up a BorderPane as the main container, placing UI components in specific regions.
    * It also sets the background color to AQUA.
    */
    private void initMainLayout() {
        // Create a new BorderPane to serve as the main layout container
        mainLayout = new BorderPane();
        
        // Set the 'borderPane' (containing algorithm options) to the right side of the main layout
        mainLayout.setRight(borderPane);
        // Set the 'group' (containing 3D visualizations) to the center of the main layout
        mainLayout.setCenter(group);
        // Define a background color for the main layout
        BackgroundFill backgroundFill = new BackgroundFill(Color.AQUA, null, null);
        Background background = new Background(backgroundFill);
        // Apply the background color to the main layout
        mainLayout.setBackground(background);
    }

    
    /**
    * Initializes a label with the title "KNAPSACK PROBLEM" and custom styling.
    * This method creates a label, sets its text, position, and style attributes, and adds it to the right side of 'borderPane'.
    * The title is styled with a specific font family, size, text color, boldness, and letter spacing.
    */
    private void initLabel() {
        // Create a new label with the text "KNAPSACK PROBLEM"
        Label Title = new Label("KNAPSACK PROBLEM");
        
        // Set the x-coordinate translation to position the label to the left
        Title.setTranslateX(-80);
        // Apply custom style to the label, including font family, size, text color, boldness, and letter spacing
        Title.setStyle("-fx-font-family: 'Helvetica Bold'; -fx-font-size: 25; -fx-text-fill: white; -fx-font-weight: bold; -fx-letter-spacing: 0.1em;");
        // Set the label as the right component of 'borderPane'
        borderPane.setRight(Title);
        
    }

    /**
    * Initializes the left side of the UI layout with a VBox containing algorithm and shape selection ComboBoxes,
    * algorithm-specific image representation, and shape-specific images (pentominos or parcels).
    * This method sets up the UI components, their positions, and handles selection events.
    */
    private void initVBoxAlgo() {
        // Initialize ComboBox for algorithm selection
        ComboBox<String> botList = initAlgoList();

        // Initialize ComboBox for shape selection
        ComboBox<String> shapeList = initShapList();
        
        // Set translation values for positioning algorithm ComboBox
        botList.setTranslateX(200);
        // Set translation values for positioning shape ComboBox
        shapeList.setTranslateX(0);
        
        botList.setTranslateY(40);
        
        // Set translation values for positioning algorithm images group
        algoGroup.setTranslateX(200);
        algoGroup.setTranslateY(80);
        
        // Set translation values for positioning shape images group
        pentParcels.setTranslateX(0);
        pentParcels.setTranslateY(80);
        
        // Create a VBox to hold the ComboBoxes and image groups
        VBox vbox = new VBox(15); 
        vbox.getChildren().addAll(botList,shapeList,algoGroup,pentParcels); 
       
        // Set translation values for positioning the VBox
        vbox.setTranslateY(80); 
        vbox.setTranslateX(50);

        // Set preferred width for the VBox
        vbox.setPrefWidth(150);
        // Set the VBox as the left component of 'borderPane'
        borderPane.setLeft(vbox);

        // Event handler for shape selection ComboBox
        shapeList.setOnAction(e -> {
                        String selectedShape = shapeList.getValue();

                       // Check the selected shape and draw the corresponding images
                        if ("Pentominos".equals(selectedShape)) {
                            type = "Pe";
                            drawPentominos();
                        } else if ("Parcels".equals(selectedShape)) {
                            type = "P";
                            drawParcels();
                        }
                    });

        // Event handler for algorithm selection ComboBox
        botList.setOnAction(e -> {
                        String selectedShape = botList.getValue();
                        // Check the selected algorithm and draw the corresponding image
                        if (selectedShape.equals("Greedy")) {
                            dlxSelected = false;
                            drawGreed();
                        } else if (selectedShape.equals("Dancing Links")) {
                            dlxSelected = true;
                            drawDancing();
                        }
                    });
    }


    /**
    * Initializes a ComboBox for selecting between different shapes (Pentominos or Parcels).
    *
    * @return The ComboBox instance with shape options.
    */
    private ComboBox<String> initShapList() {
        // Create a list of shape options
        ObservableList<String> options2 = FXCollections.observableArrayList( "Pentominos","Parcels" );
        // Create a ComboBox with shape options
        ComboBox<String> shapeList = new ComboBox<>(options2);
        // Set the default value for the ComboBox
        shapeList.setValue("Which Shapes?");
        // Set the preferred width for the ComboBox
        shapeList.setPrefWidth(200);
        // Return the initialized ComboBox
        return shapeList;
    }

    /**
    * Initializes a ComboBox for selecting between different algorithms (Dancing Links or Greedy).
    *
    * @return The ComboBox instance with algorithm options.
    */
    private ComboBox<String> initAlgoList() {
        // Create a list of algorithm options
        ObservableList<String> options1 = FXCollections.observableArrayList( "Dancing Links","Greedy" );
        // Create a ComboBox with algorithm options
        ComboBox<String> botList = new ComboBox<>(options1);
        // Set the default value for the ComboBox
        botList.setValue("Which Algorithm?");
        // Set the preferred width for the ComboBox
        botList.setPrefWidth(200);
        // Return the initialized ComboBox
        return botList;
    }

    /**
    * Initializes a BorderPane with a specified style and preferred width.
    *
    * @return The initialized BorderPane instance.
    */
    private BorderPane initBorderPane() {
        // Create a new BorderPane
        BorderPane borderPane = new BorderPane();
        // Set the style of the BorderPane
        borderPane.setStyle("-fx-background-color: navy; -fx-border-color: black; -fx-border-width: 2px; ");
        // Set the preferred width for the BorderPane
        borderPane.setPrefWidth(250);
        // Return the initialized BorderPane
        return borderPane;
    }

    /**
    * Initializes mouse event handlers to enable rotation of the 3D scene.
    */
    private void mousy() {
    // Set mouse-pressed event handler for the group
    group.setOnMousePressed(event -> {
        // Record the initial mouse coordinates
        mouseX = event.getSceneX();
        mouseY = event.getSceneY();
    });

    // Set mouse-dragged event handler for the group
    group.setOnMouseDragged(event -> {
        // Calculate the change in mouse coordinates
        double deltaX = event.getSceneX() - mouseX;
        double deltaY = event.getSceneY() - mouseY;

       // Calculate the center of the 3D scene
        Point3D center = calculateCenter(group);

        // Create rotation transforms around X and Y axes
        Rotate rotateX = new Rotate(-deltaY, center.getX(), center.getY(), center.getZ(), Rotate.X_AXIS);
        Rotate rotateY = new Rotate(deltaX, center.getX(), center.getY(), center.getZ(), Rotate.Y_AXIS);

        // Apply the rotation transforms to the group
        group.getTransforms().addAll(rotateX, rotateY);

        // Update the initial mouse coordinates
        mouseX = event.getSceneX();
        mouseY = event.getSceneY();
    });
}

    /**
    * Calculates the center point of the 3D scene represented by the group.
    * 
    * @param group The group containing 3D objects (e.g., boxes).
    * @return The Point3D representing the center of the 3D scene.
    */
    private Point3D calculateCenter(Group group) {
        // Initialize variables to store total translations in X, Y, and Z axes, and count of objects
        double totalX = 0, totalY = 0, totalZ = 0;
        int count = 0;
        
        // Iterate through the children of the group
        for (Node node : group.getChildren()) {
            // Check if the child is an instance of Box (a 3D object)
            if (node instanceof Box) {
                Box box = (Box) node;
                // Accumulate translation values of the box in each axis
                totalX += box.getTranslateX();
                totalY += box.getTranslateY();
                totalZ += box.getTranslateZ();
                count++; // Increment the count of 3D objects
            }
        }
    
        // Calculate and return the average translation values as the center of the 3D scene
        return new Point3D(totalX / count, totalY / count, totalZ / count);
    }

    
    /**
    * Initializes the 3D scene with boxes representing the given container.
    * Each non-zero value in the container is represented by a colored box.
    * 
    * @param container A 3D array representing the content of the scene.
    *                  Non-zero values indicate the presence of objects.
    */
    public void initCube(int[][][] container) {
        
        // Clear the existing children of the group
        group.getChildren().clear();
         
        // Iterate through the 3D container array
        for (int i = 0; i < container.length; i++) {
            for (int j = 0; j < container[0].length; j++) {
                for (int k = 0; k < container[0][0].length; k++) {
                    // Check if the current position in the container has a non-zero value
                    if(container[i][j][k] == 0) continue;
                    // Create a box representing the object at the current position
                    Box box = new Box(size,size,size);
                    box.setTranslateX(i * size);
                    box.setTranslateY(j * size );
                    box.setTranslateZ(k * size);
                    // Set the material/color of the box based on the value in the container
                    PhongMaterial material = new PhongMaterial();
                    material.setDiffuseColor(getColor(container[i][j][k])); 
                    material.setSpecularPower(7);
                    material.setSpecularColor(getColor(container[i][j][k]));
                    box.setMaterial(material);
                    // Add the box to the group
                    group.getChildren().add(box);
                }
            }
        } 
    }

    /**
    * Determines and returns a JavaFX Color based on the given integer value.
    * 
    * @param i The integer value used to determine the color.
    * @return The corresponding JavaFX Color.
    */
    private Color getColor(int i) {
        // Check the value of i and return the appropriate color
        if(i==1) {return Color.ORANGE;}
        else if(i==2) {return Color.YELLOW;}
        else if(i==3) {return Color.GREEN;}
        else if(i==4) {return Color.SEAGREEN;}
        else if(i==5) {return Color.BLUE;}
        else if(i==6) {return Color.RED;}
        // Default color if the value of i does not match any specified case
        else return Color.GRAY;
    }

    String[] pents = new String[]{"L","P","T"};

    /**
    * Draws pentomino shapes on the user interface, clearing any existing shapes.
    * Positions each pentomino type image at specific coordinates within a container.
    * Handles image loading from file, setting positions, and adding to the container.
    */
    void drawPentominos(){
        
        try {
            // Clear existing pentomino shapes from the container
            pentParcels.getChildren().clear();
            // Iterate through each pentomino type
            for (int i = 0; i < pents.length; i++) {
                
            // Load the image for the current pentomino type
            Image image = new Image(new FileInputStream("Phase3/MyFrontend/Assets/"+pents[i]+".png"));
            ImageView view = new ImageView(image);
            // Set the position for each pentomino type
            if(i == 0){
                view.setX(50); 
                view.setY(25); 

            }
            else if( i == 1){
                view.setX(100); 
                view.setY(25); 
            }
            else if( i == 2){
                view.setX(50); 
                view.setY(50); 
            }

            // Set the dimensions of the pentomino image
            view.setFitHeight(50); 
            view.setFitWidth(50); 
        
            // Add the pentomino image to the container
            pentParcels.getChildren().add(view);
            }
        } catch (FileNotFoundException e) {
            // Print a stack trace if an exception occurs while loading the images
            e.printStackTrace();
        }
    }

    String[] parcels = new String[]{"A","B","C"};
    /**
    * Draws parcel shapes on the user interface, clearing any existing shapes.
    * Positions each parcel type image at specific coordinates within a container.
    * Handles image loading from file, setting positions, and adding to the container.
    */
    void drawParcels(){
        try {
            
            // Clear existing parcel shapes from the container
            pentParcels.getChildren().clear();
            // Iterate through each parcel type
            for (int i = 0; i < parcels.length; i++) {
                
            // Load the image for the current parcel type
            Image image = new Image(new FileInputStream("Phase3/MyFrontend/Assets/"+parcels[i]+".png"));
            ImageView view = new ImageView(image);
            // Set the position for each parcel type
            if(i == 0){
                view.setX(50); 
                view.setY(25); 

            }
            else if( i == 1){
                view.setX(70); 
                view.setY(25); 
            }
            else if( i == 2){
                view.setX(50); 
                view.setY(50); 
            }
            
            // Set the dimensions of the parcel image
            view.setFitHeight(50); 
            view.setFitWidth(50); 
        
            // Add the parcel image to the container
            pentParcels.getChildren().add(view);
            }
        } catch (FileNotFoundException e) {
            // Print a stack trace if an exception occurs while loading the images
            e.printStackTrace();
        }
    }

    /**
    * Draws the representation of the Greedy algorithm on the user interface,
    * clearing any existing images. It loads the Greedy algorithm image from a file
    * and sets its position and dimensions within a container.
    */
    void drawGreed(){

        try {

            // Clear any existing images from the container
            algoGroup.getChildren().clear();
            
            // Load the image representing the Greedy algorithm
            Image image = new Image(new FileInputStream("Phase3/MyFrontend/Assets/greed.jpg"));
            ImageView view = new ImageView(image);
           
                // Set the position and dimensions of the Greedy algorithm image
                view.setX(110); 
                view.setY(50); 
                view.setFitHeight(70); 
                view.setFitWidth(70); 
        
                // Add the Greedy algorithm image to the container
                algoGroup.getChildren().add(view);
            
        } catch (FileNotFoundException e) {
            // Print a stack trace if an exception occurs while loading the image
            e.printStackTrace();
        }
    }

    /**
    * Draws the representation of the Dancing Links algorithm on the user interface,
    * clearing any existing images. It loads the Dancing Links algorithm image from a file
    * and sets its position and dimensions within a container.
    */
    void drawDancing(){
        try {
            
            // Clear any existing images from the container
            algoGroup.getChildren().clear();
            
                
            // Load the image representing the Dancing Links algorithm
            Image image = new Image(new FileInputStream("Phase3/MyFrontend/Assets/dancing.jpg"));
            ImageView view = new ImageView(image);
           
                // Set the position and dimensions of the Dancing Links algorithm image
                view.setX(110); 
                view.setY(50); 
                view.setFitHeight(70); 
                view.setFitWidth(70); 
        
                // Add the Dancing Links algorithm image to the container
                algoGroup.getChildren().add(view);
            
        } catch (FileNotFoundException e) {
            // Print a stack trace if an exception occurs while loading the image
            e.printStackTrace();
        }
    }

    /**
    * Retrieves the JavaFX Scene associated with this instance.
    *
    * @return The JavaFX Scene configured for the user interface.
    */
    public Scene getScene() {
        return scene;
    }
}