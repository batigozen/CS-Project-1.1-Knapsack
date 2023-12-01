// import javafx.scene.media.Media;
// import javafx.scene.media.MediaPlayer;
// import java.io.File;

// public class AudioPlayer {
//     private MediaPlayer mediaPlayer;

//     public AudioPlayer(String musicFile) {
//         try {
//             Media sound = new Media(new File(musicFile).toURI().toString());
//             System.out.println("URI String: " + sound);
//             mediaPlayer = new MediaPlayer(sound);
//         } catch (Exception e) {
//             System.err.println("Error with playing audio: " + e.getMessage());
//         }
//     }

//     public void play() {
//         if (mediaPlayer != null) {
//             mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE); // Loop indefinitely
//             mediaPlayer.play();
//         }
//     }

//     public void stop() {
//         if (mediaPlayer != null) {
//             mediaPlayer.stop();
//         }
//     }

//     // Additional methods like pause, resume, setVolume should follow here, perhaps 
// }
