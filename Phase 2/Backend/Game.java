package Backend;

import java.util.Random;

import Bots.BasicBot;
import Bots.Bot;
import Bots.DummyBot;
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
    Bot bot;
    public Game(int width,int height){
        this.width = width;
        this.height = height;
        board = new Board(width, height);
        logic = new Logic(board);
        
        nextPiece = getRandomPiece();
        gui = new GUI(height, width);
        listener = new KeyboardListener(this,gui.getScene());
        startPlayer = true;
        startBot = false;
    }

    public Game(String botName,int width,int height){
        this.width = width;
        this.height = height;
        board = new Board(width, height);
        logic = new Logic(board);
        
        nextPiece = getRandomPiece();
        gui = new GUI(height, width);
        startPlayer =false;
        startBot = true;
        keyboardOn = true;
        if(botName.equalsIgnoreCase("Dummy")||botName.equalsIgnoreCase("D"))
            this.bot = new DummyBot(this);
        else if(botName.equalsIgnoreCase("BasicBot")||botName.equalsIgnoreCase("B"))
            this.bot = new BasicBot(this,gui);

    }




    
    

    private long lastUpdateTime = 0;
    private long frameInterval = 10000000000L / 60;

    boolean isNewPiece = true;
    boolean startPlayer;
    boolean startBot;
    @Override
    public void handle(long currentTime) {
        if(startPlayer){
            runGame(currentTime);
            
        }
        else if(startBot){
            runBot(currentTime);
        }
    }



    public void setStart(boolean start) {
        this.startPlayer = start;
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



    private void runBot(long currentTime){
        if (currentTime - lastUpdateTime >= frameInterval) {
            
            piece = board.getCurrentPiece();
            
            if(isNewPiece){
                
                piece = nextPiece;
                nextPiece = getRandomPiece();
                System.out.println("next piece : "+ nextPiece.getName());
                 if(logic.isPlaceable(piece,isNewPiece)){
                   
                    board.addPiece(piece,nextPiece);
                    
                    
                    isNewPiece = false;              
                    lastUpdateTime = currentTime;
                    logic.clearRow();
                    
                    updateGUI();
                    return;
                }
                else 
                    this.stop();
                
            }
            
            Coordinate coordinate = piece.getCoordinate();
            int y =coordinate.y;
            int x =coordinate.x;
            
            if(logic.isPlaceable(piece,new Coordinate(x,y+1)))
            {
                
                board.removePiece(piece);
                y++;        
                piece.setCoordinate(new Coordinate(coordinate.x,y));
                board.addPiece(piece,piece.getCoordinate());
                bot.play();
                            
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
    public void updateGUI(int[][] field) {
        gui.setState(field);
    }


    // l,x,t,x,z
    int counter = 0;
    private Piece getRandomPiece() {
        // if(counter==5) counter = 0;
        // int[] shapes = {8,0,3,0,2};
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
        if(keyboardOn|| startBot)  {
        logic.moveDown();
    updateGUI();}
    }



    public void rotate() {
        if(keyboardOn || startBot){
        logic.rotate();
    updateGUI();}
    }


    public boolean isPlaceable(Piece piece,Coordinate c){
        return logic.isPlaceable(piece, c);
    }

    public Scene getScene() {
        return gui.getScene();
    }



    public Board getBoard() {
        return board;
    }



    public void setBoard(Board board) {
        this.board = board;
    }



    public Logic getLogic() {
        return logic;
    }



    public void setLogic(Logic logic) {
        this.logic = logic;
    }



    public int getWidth() {
        return width;
    }



    public void setWidth(int width) {
        this.width = width;
    }



    public int getHeight() {
        return height;
    }



    public void setHeight(int height) {
        this.height = height;
    }



    public void setPiece(Piece piece) {
        this.piece = piece;
    }



    public void setNextPiece(Piece nextPiece) {
        this.nextPiece = nextPiece;
    }



    public KeyboardListener getListener() {
        return listener;
    }



    public void setListener(KeyboardListener listener) {
        this.listener = listener;
    }



    public GUI getGui() {
        return gui;
    }



    public void setGui(GUI gui) {
        this.gui = gui;
    }



    public boolean isKeyboardOn() {
        return keyboardOn;
    }



    public void setKeyboardOn(boolean keyboardOn) {
        this.keyboardOn = keyboardOn;
    }



    public long getLastUpdateTime() {
        return lastUpdateTime;
    }



    public void setLastUpdateTime(long lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }



    public long getFrameInterval() {
        return frameInterval;
    }



    public void setFrameInterval(long frameInterval) {
        this.frameInterval = frameInterval;
    }



    public boolean isNewPiece() {
        return isNewPiece;
    }



    public void setNewPiece(boolean isNewPiece) {
        this.isNewPiece = isNewPiece;
    }



    



    public int getCounter() {
        return counter;
    }



    public void setCounter(int counter) {
        this.counter = counter;
    }



    
    public void removePiece(Piece p){
        board.removePiece(p);
    }

    public void addPiece(Piece piece2) {
        board.addPiece(piece2,piece2.getCoordinate());
    }
    

}
