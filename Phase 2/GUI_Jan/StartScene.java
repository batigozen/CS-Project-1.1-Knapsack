// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Alert;
// import javafx.scene.control.Alert.AlertType;
// import javafx.scene.control.Button;
// import javafx.scene.control.ButtonType;
// import javafx.scene.control.ComboBox;
// import javafx.scene.layout.Background;
// import javafx.scene.layout.BackgroundImage;
// import javafx.scene.layout.BackgroundPosition;
// import javafx.scene.layout.BackgroundRepeat;
// import javafx.scene.layout.BackgroundSize;
// import javafx.scene.layout.BorderPane;
// import javafx.scene.layout.VBox;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;
// import javafx.scene.image.Image;


// public class StartScene {
//     private Scene scene;

//     public StartScene(Stage primaryStage) {

//         Text welcomeText = new Text("Welcome to Pentomino 3000");
//         welcomeText.setFont(Font.font("Arial", FontWeight.BOLD, 40)); 
//         welcomeText.setFill(Color.BLACK);

//         //add image
//         BackgroundImage imageStart = new BackgroundImage(new Image("file:///Users/whoohw/dev/masi-cs-code/Project_1.1/Phase2/gui/lib/Tertris.png", 300, 300, false, true),BackgroundRepeat.REPEAT, BackgroundRepeat.REPEAT, BackgroundPosition.DEFAULT,BackgroundSize.DEFAULT);


//         Button startButton = new Button("START");
//         startButton.setPrefSize(150, 75);
//         //startButton.setOnAction(e -> primaryStage.setScene(new GameScene().getScene()));
//         //startButton.setOnAction(e -> new GameScene(primaryStage));
//         startButton.setOnAction(e -> {
//         primaryStage.setScene(new GameScene(primaryStage).getScene());
//         });

//         Button quitButton = new Button("QUIT");
//         quitButton.setPrefSize(50, 50);
//         quitButton.setOnAction(e -> {
//         exit(primaryStage);
//         });

//         ComboBox<String> difficultyDropdown = new ComboBox<>();
//         difficultyDropdown.getItems().addAll("easy", "medium", "hard");
//         difficultyDropdown.setPromptText("Difficulty");
//         difficultyDropdown.setPrefSize(200, 30);

//         VBox vbox = new VBox(50,welcomeText,startButton, difficultyDropdown, quitButton);
//         vbox.setAlignment(Pos.CENTER);

//         BorderPane borderPane = new BorderPane();
//         borderPane.setCenter(vbox);
//         borderPane.setBackground(new Background(imageStart));
        
//         scene = new Scene(borderPane, 700, 750);
//     }

//     public Scene getScene() {
//         return scene;
//     }


//      public void exit (Stage primaryStage){
//         Alert alert = new Alert(AlertType.CONFIRMATION);
//         alert.setTitle("Exiting");
//         alert.setHeaderText("You are about to exit Pentomino Tetris");
//         alert.setContentText("Do you really want to exit the game?");

//         if(alert.showAndWait().get() == ButtonType.OK){
//             System.out.println("You succefully left the Game");
//             primaryStage.close();
//         }
//     }
// }

