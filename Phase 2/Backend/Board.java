package Backend;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import Utilities.Helper;

public class Board {
    
    private int width;
    private int height;
    private int[][] field = new int[width][height]; // Change the size of it
    private Piece currentPiece;
    private Piece nextPiece;

    private Map<String,Piece> map;

    private int score;
    private List<Integer> clearedIndeces;
    // Methods
    public Board(int width, int height) {
        this.width = width;
        this.height = height;
        this.field = new int[height][width];
        emptyBoard();
        this.map= new HashMap<>();
        clearedIndeces = new ArrayList<>();
        score = 0;
    }

    private void emptyBoard() {
        for (int i = 0; i < field.length; i++) {
            for (int j = 0; j < field[0].length; j++) {
                field[i][j] = -1;
            }
        }
    }

    

    
    protected void removePiece(Piece piece) {
        int[][] shape = piece.getShape();

        int x = piece.getCoordinate().x;
        int y = piece.getCoordinate().y;


        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[i].length; j++) {
                if(shape[i][j]==1)
                    field[x + i][y + j] =-1;
            }
        }
    }

    protected void addPiece(Piece piece,Piece nextPiece){
        setCurrentPiece(piece);
        setNextPiece(nextPiece);
        int[][] shape = piece.getShape();

        int x = piece.getCoordinate().x;
        int y = piece.getCoordinate().y;

        int id = piece.getId();

        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[i].length; j++) {
                if(shape[i][j]==1)
                    field[x + i][y + j] =id;
            }
        }
    }

    protected void addPiece(Piece piece, Coordinate c) {
        
        setCurrentPiece(piece);
        setNextPiece(nextPiece);
        int[][] shape = piece.getShape();

        int x = piece.getCoordinate().x;
        int y = piece.getCoordinate().y;

        int id = piece.getId();

        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[i].length; j++) {
                if(shape[i][j]==1)
                    field[x + i][y + j] =id;
            }
        }
    }

    protected int[][] copyField() {
        int[][] copyField = new int[field.length][field[0].length];
        for (int i = 0; i < field.length; i++) {
            for (int j = 0; j < field[0].length; j++) {
                copyField[i][j] = field[i][j];
            }
        }
        return copyField;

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

    public int[][] getField() {
        return field;
    }

    public void setField(int[][] field) {
        this.field = field;
    }

    public Piece getCurrentPiece() {
        return currentPiece;
    }

    public void setCurrentPiece(Piece currentPiece) {
        this.currentPiece = currentPiece;
    }

    public Piece getNextPiece() {
        return nextPiece;
    }

    public void setNextPiece(Piece nextPiece) {
        this.nextPiece = nextPiece;
    }

    

    public Board copy(){
        Board copyBoard = new Board(this.width, this.height);
        int[][] copyField = new int[height][width];
    
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                copyField[i][j] = this.field[i][j];
            }
        }
    
        copyBoard.setField(copyField);
        return copyBoard;
    }
}