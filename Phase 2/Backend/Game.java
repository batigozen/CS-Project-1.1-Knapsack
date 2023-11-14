package Backend;

import java.util.Random;

import Frontend.GUI;
import Listener.KeyboardListener;
import Utilities.Data;
import javafx.animation.AnimationTimer;
import javafx.scene.Scene;

public class Game extends AnimationTimer {
    
    Board board;
    Logic logic;
    int width,height;
    Piece piece;
    Piece nextPiece;

    KeyboardListener listener;
    GUI gui;
    boolean keyboardOn;
    public Game(int width,int height){
        this.width = width;
        this.height = height;
        board = new Board(width, height);
        logic = new Logic(board);
        
        nextPiece = getRandomPiece();
        gui = new GUI(height, width);
        listener = new KeyboardListener(this,gui.getScene());
       
    }




    
    

    private long lastUpdateTime = 0;
    private long frameInterval = 100000000000L / 60;

    boolean isNewPiece = true;
    boolean start = true;
    @Override
    public void handle(long currentTime) {
        if(start){
            runGame(currentTime);
        
    }
    }



    public void setStart(boolean start) {
        this.start = start;
    }


    private void runGame(long currentTime) {
        if (currentTime - lastUpdateTime >= frameInterval) {
            
            piece = board.getCurrentPiece();
            
            if(isNewPiece){
                
                piece = nextPiece;
                nextPiece = getRandomPiece();
                System.out.println("next piece : "+ nextPiece.getName());
                 if(logic.isPlaceable(piece,isNewPiece)){
                    keyboardOn = false;
                    board.addPiece(piece,nextPiece);
                    
                    keyboardOn = true;
                    isNewPiece = false;              
                    lastUpdateTime = currentTime;
                    logic.clearRow();
                    keyboardOn = true;
                    updateGUI();
                    return;
                }
                else 
                    this.stop();
                
            }
            keyboardOn = true;
            Coordinate coordinate = piece.getCoordinate();
            int y =coordinate.y;
            int x =coordinate.x;
            
            if(logic.isPlaceable(piece,new Coordinate(x,y+1)))
            {
                keyboardOn = false;
                board.removePiece(piece);
                y++;        
                piece.setCoordinate(new Coordinate(coordinate.x,y));
                board.addPiece(piece,piece.getCoordinate());
                keyboardOn = true;
                            
            }
            else{
                keyboardOn = false;
                isNewPiece = true;
                logic.clearRow();
            }
                
            lastUpdateTime = currentTime;
            updateGUI();
        
        }
    }



    private void updateGUI() {
        gui.setState(board.getField());
    }



    int counter = 0;
    private Piece getRandomPiece() {
        // if(counter==3) counter = 0;
        // int[] shapes = {8,6,5};
        // int r = shapes[counter];
        int r = new Random().nextInt(12);
        // counter++;
        int[][] shape = Data.getShape(r);
        int fix = r==1 ? 2:1;
        Coordinate coordinate = new Coordinate((height/2)-fix,0);
        return new Piece(shape, r, Data.PENTLETTERS[r],coordinate);
    }



    public char getNextPieceName() {
        return nextPiece.getName();
    }


    public Piece getPiece() {
        return board.getCurrentPiece();
    }
    public Piece getNextPiece() {
        return board.getCurrentPiece();
    }



    public void moveLeft() {
        if(keyboardOn){
        logic.moveLeft();
        updateGUI();
}
    }



    public void moveRight() {
        if(keyboardOn){
        logic.moveRight();
    updateGUI();}
    }



    public void moveDown() {
        if(keyboardOn)  {
        logic.moveDown();
    updateGUI();}
    }



    public void rotate() {
        if(keyboardOn){
        logic.rotate();
    updateGUI();}
    }


    public boolean isPlaceable(Piece piece,Coordinate c){
        return logic.isPlaceable(piece, c);
    }

    public Scene getScene() {
        return gui.getScene();
    }



    
    

}
