// package Testing;

// import java.io.BufferedWriter;
// import java.io.FileWriter;
// import java.io.IOException;
// import java.text.SimpleDateFormat;
// import java.util.Date;

// import Backend.Game;
// import Backend.Logic;
// import Frontend.IntroScene;

// // bot = "p" = Player;
// // bot = "d" = Dummy Bot;
// // bot = "b" = Basic Bot;
// // bot = "a" = Advanced Bot; 

// import Backend.Logic;

// public class testing {
    

// public static void main(String[] args) {
    
// //     testing testing = new testing();
// //     int score = Logic.getScore();
// //     testing.writeScoreToFile(score);
// // }

// public void writeScoreToFile(int score) {
//     String fileName = "game_scores.txt"; 
//     //SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
//     //String dateString = formatter.format(new Date());

//     try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
//         String line = score + "," + "\n";
//         writer.write(line);
//     } catch (IOException e) {
//         e.printStackTrace();
//     }
// }

// }
