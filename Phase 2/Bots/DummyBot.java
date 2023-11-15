package Bots;

import Backend.Coordinate;
import Backend.Game;
import Backend.Piece;
import java.util.Random;
public class DummyBot extends Bot {
    
    Random rand;
    public DummyBot(Game game) {
        super(game);
        rand = new Random();
    }
    boolean newPiece = true;
    private void randomMove() {
        
        int randomRotate = rand.nextInt(3);

        int randomX = rand.nextInt(game.getHeight());
        if(newPiece)
            game.removePiece(game.getPiece());
        game.getPiece().setCoordinate(new Coordinate(randomX, 0));
        
        if(game.isPlaceable(game.getPiece(), new Coordinate(randomX, 0))){
            for (int i = 0; i < randomRotate; i++) {
                game.rotate();
            }
            game.addPiece(game.getPiece());
            game.moveDown();
            return;
        }

        else{
            newPiece =false;
            randomMove();
            newPiece = true;
        }

        
        

        
        
        
        
        
    }

    @Override
    public void play() {
        randomMove();
    }

    
}

