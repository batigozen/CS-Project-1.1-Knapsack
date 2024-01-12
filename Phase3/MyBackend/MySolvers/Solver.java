package Phase3.MyBackend.MySolvers;

import Phase3.MyBackend.Pieces.Piece3D;

public abstract class Solver implements ISolver {
    
    final int WIDTH;
    final int HEIGHT;
    final int DEPTH;
    
    char[] input;
    Piece3D[] pieces;
    public Solver(final int WIDTH,final int HEIGHT,int DEPTH, char[] input) {
        this.WIDTH = WIDTH;
        this.HEIGHT = HEIGHT;
        this.DEPTH = DEPTH;
        this.input = input;
        pieces = initPieces();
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
