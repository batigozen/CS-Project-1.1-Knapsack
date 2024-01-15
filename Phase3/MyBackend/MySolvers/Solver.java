package Phase3.MyBackend.MySolvers;

import java.util.ArrayList;
import java.util.List;

import Phase3.MyBackend.Pieces.Piece3D;

public abstract class Solver implements ISolver {
    
    final int WIDTH;
    final int HEIGHT;
    final int DEPTH;
    
    String type;
    List<Piece3D> pieces;
    public Solver(final int WIDTH,final int HEIGHT,int DEPTH, String input) {
        this.WIDTH = WIDTH;
        this.HEIGHT = HEIGHT;
        this.DEPTH = DEPTH;
        // this.input = input;
        // pieces = initPieces();
        type = input;
        pieces = new ArrayList<>();
    }

    
    private Piece3D[] initPieces() {
        // use input to create the pieces and return them
        return null;
    }


    public int getWIDTH() {
        return WIDTH;
    }
    public int getHEIGHT() {
        return HEIGHT;
    }
    


    
    
}
