// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.canvas.Canvas;
// import javafx.scene.control.Alert;
// import javafx.scene.control.Alert.AlertType;
// import javafx.scene.control.Button;
// import javafx.scene.control.ButtonType;
// import javafx.scene.control.Label;
// import javafx.scene.image.Image;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.paint.CycleMethod;
// import javafx.scene.paint.LinearGradient;
// import javafx.scene.paint.Stop;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.stage.Stage;

// public class GameScene {
//     private Scene scene;
//     private AudioPlayer audioPlayer;

//     public GameScene(Stage primaryStage) {

//         BackgroundImage imageGame = new BackgroundImage(new Image("file:///Users/whoohw/dev/masi-cs-code/Project_1.1/Phase2/gui/lib/hundBackrgound.jpg", 300, 300, false, true),BackgroundRepeat.REPEAT, BackgroundRepeat.REPEAT, BackgroundPosition.DEFAULT,BackgroundSize.DEFAULT);

// //Border Centre window (game)
//         BorderStrokeStyle borderStyleCentral = BorderStrokeStyle.SOLID;
//         BorderWidths borderWidthsCentral = new BorderWidths(6); 
//         BorderStroke borderStrokeCentral = new BorderStroke(Color.WHITE, borderStyleCentral, CornerRadii.EMPTY, borderWidthsCentral);


// //Border Left window (score)
//         BorderStrokeStyle borderStyleLeft = BorderStrokeStyle.SOLID;
//         BorderWidths borderWidthsLeft = new BorderWidths(6);
//         BorderStroke borderStrokeLeft = new BorderStroke(Color.ORANGE, borderStyleLeft, CornerRadii.EMPTY, borderWidthsLeft);

// //Border Right window (NextPiece)
//         BorderStrokeStyle borderStyleRight = BorderStrokeStyle.SOLID;
//         BorderWidths borderWidthsRight = new BorderWidths(6);
//         BorderStroke borderStrokeRight = new BorderStroke(Color.BLUEVIOLET, borderStyleRight, CornerRadii.EMPTY, borderWidthsRight);


// // Central game area for Tetris figures
//         Canvas gameCanvas = new Canvas(300, 900); 
//         Pane centralWindow = new Pane(gameCanvas);
//         centralWindow.setBorder(new Border(borderStrokeCentral));
//         LinearGradient gradientCentre = new LinearGradient(0, 0, 1, 1, true, CycleMethod.NO_CYCLE,new Stop(0, Color.LIGHTGREEN),new Stop(1, Color.LIGHTYELLOW));
//         centralWindow.setBackground(new Background(new BackgroundFill(gradientCentre, CornerRadii.EMPTY, Insets.EMPTY)));
//         centralWindow.setMinSize(100, 300);

 
// // Left window for the score
//         Label scoreLabel = new Label("Score: 0"); 
//         scoreLabel.setTextFill(Color.WHITE);
//         VBox leftWindow = new VBox(scoreLabel);
//         leftWindow.setBorder(new Border(borderStrokeLeft));
//         leftWindow.setBackground(new Background(new BackgroundFill(Color.LIGHTBLUE, CornerRadii.EMPTY, Insets.EMPTY)));
//         Image bgImageLeft = new Image("file:///Users/whoohw/dev/masi-cs-code/Project_1.1/Phase2/gui/lib/whySoStupid.jpeg");
//         BackgroundImage bg = new BackgroundImage(bgImageLeft, BackgroundRepeat.REPEAT,BackgroundRepeat.REPEAT, BackgroundPosition.DEFAULT,BackgroundSize.DEFAULT);
//         leftWindow.setBackground(new Background(bg));
//         leftWindow.setPrefSize(200, 400);
      

// // Right window for showing the next piece
//         Canvas nextPieceCanvas = new Canvas(200, 400); // Size can be adjusted
//         Pane rightWindow = new Pane(nextPieceCanvas);
//         rightWindow.setBorder(new Border(borderStrokeRight));
//         LinearGradient gradientRight = new LinearGradient(0, 0, 1, 1, true, CycleMethod.NO_CYCLE,new Stop(0, Color.LIGHTCYAN),new Stop(1, Color.LIGHTYELLOW));
//         rightWindow.setBackground(new Background(new BackgroundFill(gradientRight, CornerRadii.EMPTY, Insets.EMPTY)));
//         rightWindow.setPrefSize(200, 400); 


//         String musicFile = "/Users/whoohw/dev/masi-cs-code/Project_1.1/Phase2/gui/lib/LittleDoYouKnowCryBaby.mp3"; 
//         audioPlayer = new AudioPlayer(musicFile);
//         audioPlayer.play();


//         HBox hbox = new HBox(40, leftWindow, centralWindow, rightWindow); 
// //dynamic window size
//         HBox.setHgrow(centralWindow, Priority.ALWAYS); 
//         hbox.setAlignment(Pos.CENTER);
//         hbox.setPadding(new Insets(50, 50, 50, 50)); 

//         Button pauseButton = new Button("PAUSE");
//         pauseButton.setFont(Font.font("Arial", FontWeight.BOLD, 15));
//         pauseButton.setBackground(new Background(new BackgroundFill(Color.RED, new CornerRadii(5), Insets.EMPTY)));
//         pauseButton.setTextFill(Color.WHITE);
//         // TODO: Implement stop button functionality

//         Button goBackButton = new Button("GO BACK");
//         goBackButton.setOnAction(e -> {
//         primaryStage.setScene(new StartScene(primaryStage).getScene());
//         });
//         goBackButton.setFont(Font.font("Arial", FontWeight.BOLD, 15));
//         goBackButton.setBackground(new Background(new BackgroundFill(Color.ROSYBROWN, new CornerRadii(5), Insets.EMPTY)));
//         goBackButton.setTextFill(Color.WHITE);


//         Button quitButton = new Button("QUIT");
//         quitButton.setOnAction(e -> {
//         exit(primaryStage);
//         });
//         quitButton.setFont(Font.font("Arial", FontWeight.BOLD, 15));
//         quitButton.setBackground(new Background(new BackgroundFill(Color.ROYALBLUE, new CornerRadii(5), Insets.EMPTY)));
//         quitButton.setTextFill(Color.WHITE);


//         HBox buttonBox = new HBox(165,goBackButton,pauseButton,quitButton);
//         buttonBox.setAlignment(Pos.CENTER);
//         buttonBox.setPadding(new Insets(0,0,40,0));

//         VBox vbox = new VBox(15, hbox,buttonBox); 
//         vbox.setAlignment(Pos.CENTER);

//         BorderPane borderPane = new BorderPane();
//         borderPane.setCenter(vbox);
//         borderPane.setBackground(new Background(imageGame));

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
