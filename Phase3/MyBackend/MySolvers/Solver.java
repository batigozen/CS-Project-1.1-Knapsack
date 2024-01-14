package Phase3.MyBackend.MySolvers;

import java.util.List;

import Phase3.MyBackend.Pieces.Piece3D;

public abstract class Solver implements ISolver {
    
    final int WIDTH;
    final int HEIGHT;
    final int DEPTH;
    
    char[] input;
    List<Piece3D> pieces;
    public Solver(final int WIDTH,final int HEIGHT,int DEPTH, List<Piece3D> input) {
        this.WIDTH = WIDTH;
        this.HEIGHT = HEIGHT;
        this.DEPTH = DEPTH;
        // this.input = input;
        // pieces = initPieces();
        pieces = input;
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
    public char[] getInput() {
        return input;
    }
    public void setInput(char[] input) {
        this.input = input;
    }


    
    
}
