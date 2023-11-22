package Listener;


import Backend.Game;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class KeyboardListener implements EventHandler<KeyEvent>  {

    Game board;
    Scene scene;

    


    public KeyboardListener(Game board,Scene scene) {
        this.board = board;
        this.scene = scene;
        scene.addEventFilter(KeyEvent.KEY_PRESSED, this);
    }




    @Override
    public void handle(KeyEvent key) {
        KeyCode keyCode = key.getCode();
        if(keyCode== KeyCode.RIGHT){
            board.moveRight();
        }
        else if(keyCode== KeyCode.LEFT){
            board.moveLeft();
        }
        else if(keyCode== KeyCode.SPACE){
            board.moveDown();
        }
        else if(keyCode== KeyCode.SHIFT){
            board.rotate();
        }
        else if(keyCode== KeyCode.DOWN){
            board.moveDownOne();
        }
        


        
    }


    
}
