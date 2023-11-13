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

    

    void addScore(int lines){

        if(lines==1) score += 10;
        else if(lines==2) score += 25;
        else if(lines==3) score += 40;
        else if(lines==4) score += 70;
        
        else if(lines==5) score += 90;
        else if(lines>5) score += 100;
        else return;
    }
    
    protected void clearRow() {
        
        boolean gravityCheck = false;
        clearedIndeces.clear();
        outerloop:
        for (int i=0;i<field[0].length; i++) {
            boolean flag = false;
            
            for (int j = 0; j < field.length; j++) 
                if(field[j][i]==-1){
                    flag = false;
                    continue outerloop;
            }
            flag = true;
            if(flag){
                clearedIndeces.add(i);
                for (int j = 0; j < height; j++) {
                    field[j][i] = -1;
                }
                gravityCheck = true;
            }

        }
        
        if(gravityCheck){
            addScore(clearedIndeces.size());
            runNaiveGravity();
            cascadeGravity();
            clearRow();
            System.out.println(score);
        }
            
        
    }

    private void niveGravity(int index){

        int[][] copyField = new int[field.length][field[0].length];

        for (int i = 0; i < field.length; i++) {
            for (int j = 0; j < field[i].length; j++) {
                copyField[i][j] = field[i][j];
            }
        }


        for(int i=index-1;i>=0;i--){
            for(int j=0;j<field.length;j++){
                copyField[j][i+1]=field[j][i];
            }
        }
        for(int j=0;j<field.length;j++){
            copyField[j][0]=-1;
        } 

        setField(copyField);
        
    } 
    private void runNaiveGravity(){
        for (Integer index : clearedIndeces) {
            niveGravity(index);
        }
    }

    // find new shapes or parts of shapes
     private int[][] getShape(int[][] copyField,int id, Coordinate c){
        int x = c.x,  y= c.y;
        if(checkXY(field,x,y) || field[x][y]!=id || copyField[x][y] == 1){
            return copyField;
            
        }
        copyField[x][y]=1;

        if (x + 1 < field.length && field[x + 1][y] == id ) {
            getShape(copyField, id,new Coordinate(x+1, y));
        }

        if (x - 1 >= 0 && field[x - 1][y] == id) {
            getShape(copyField, id,new Coordinate(x-1, y));
        }

        if (y + 1 < field[0].length && field[x][y + 1] == id) {
            getShape(copyField, id, new Coordinate(x, y+1));
        }

        if (y - 1 >= 0 && field[x][y - 1] == id) {
            getShape(copyField, id, new Coordinate(x, y-1));
        }

        return copyField;
     }

     boolean cas = false;
     protected void cascadeGravity(){
        cas = false;
        fillMap();
        
        for (Piece piece : map.values()) {
            moveParts(piece, piece.getCoordinate());
        }
        if(cas) cascadeGravity();
     }

    private void moveParts(Piece piece,Coordinate c) {
        
        int x = piece.getCoordinate().x;
        int y = piece.getCoordinate().y+1;
        if(isPlaceable(piece, new Coordinate(x, y))){
            cas = true;
            this.removePiece(piece);
            piece.setCoordinate(new Coordinate(x, y));
            this.addPiece(piece, piece.getCoordinate());
            moveParts(piece, piece.getCoordinate());
        }
        else
            return;
    }

     protected void fillMap(){
        map.clear();
        for (int i = 0; i < field.length; i++) {
            for (int j = 0; j < field[0].length; j++) {
                if(field[i][j]!=-1){
                    int id=field[i][j];
                    int[][] copyField = new int[field.length][field[0].length];
                    int[][] shape = getShape(copyField, id, new Coordinate(i,j));
                    String stringShape=fieldToString(shape);
                    if(!map.containsKey(stringShape)){
                        Coordinate c =new Coordinate(-1, -1);
                        
                        outerloop:
                        for (int x = 0; x <shape.length; x++) {
                            for (int y = 0; y < shape[0].length; y++) {
                                
                                if(shape[x][y]!=0){
                                   c.setX(x);
                                   break outerloop;
                                }
                                
                            }
                        }
                        outerloop:
                        for (int x = 0; x <shape[0].length; x++) {
                            for (int y = 0; y < shape.length; y++) {
                               
                                if(shape[y][x]==1){
                                   c.setY(x);
                                   break outerloop;
                                }
                                
                            }
                        }
                        
                        Piece piece=new Piece(Helper.submatrix(shape), id, 'R', c);
                        map.put(stringShape, piece);

                    }
                }
                
                
            }
            
        }
     }





     private String fieldToString(int[][] field) {
		String s = "";
		// Iterate through the 2D array to build the string representation
		for (int i = 0; i < field.length; i++) {
			for (int j = 0; j < field[0].length; j++) {
				s += field[i][j];
			}
		}
		return s; // Return the concatenated string representing the game field
	}


    private boolean checkXY(int[][] field,int x, int y) {
        if (x < 0 || y < 0 || x > field.length || y > field[0].length)
			return true;
        return false;
    }

    protected boolean isPlaceable(Piece p, Coordinate c) {
        boolean horOutOfBound = (c.x<=this.getHeight()-p.getShape().length)&&(c.x>=0);
        boolean verOutOfBound =  c.y<=this.getWidth()-p.getShape()[0].length&&c.y>=0;
        if(!horOutOfBound || ! verOutOfBound)
            return false;

		Board copyBoard = this.copy();
		
        copyBoard.removePiece(p);
        int [][] copyField =copyBoard.getField();
        
        int [][] piece = p.getShape(); 
        int pieceID = p.getId();

		for(int i = 0; i < piece.length; i++) // loop over x position of pentomino
        {
            for (int j = 0; j < piece[i].length; j++) // loop over y position of pentomino
            {
                if (piece[i][j] == 1)
                {
                    // Add the ID of the pentomino to the board if the pentomino occupies this square
                    
                    copyField[c.x + i][c.y + j] += (pieceID+1);
                    
					if(copyField[c.x + i][c.y + j] != pieceID)
						return false;
                }
            }
        }
		return true;
    }

    protected boolean isPlaceable(Piece p,boolean isNewPiece) {
        Coordinate c = p.getCoordinate();
        boolean horOutOfBound = (c.x<=this.getHeight()-p.getShape().length)&&(c.x>=0);
        boolean verOutOfBound =  c.y<=this.getWidth()-p.getShape()[0].length&&c.y>=0;
        if(!horOutOfBound || ! verOutOfBound)
            return false;

		Board copyBoard = this.copy();
		if(!isNewPiece)
            copyBoard.removePiece(p);
        int [][] copyField =copyBoard.getField();
        
        int [][] piece = p.getShape(); 
        int pieceID = p.getId();

		for(int i = 0; i < piece.length; i++) // loop over x position of pentomino
        {
            for (int j = 0; j < piece[i].length; j++) // loop over y position of pentomino
            {
                if (piece[i][j] == 1)
                {
                    // Add the ID of the pentomino to the board if the pentomino occupies this square
                    
                    copyField[c.x + i][c.y + j] += (pieceID+1);
					if(copyField[c.x + i][c.y + j] != pieceID)
						return false;
                }
            }
        }
		return true;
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

    public void moveRight() {
        int x = currentPiece.getCoordinate().x+1;
        int y = currentPiece.getCoordinate().y;
        if(isPlaceable(currentPiece, new Coordinate(x, y))){
            this.removePiece(currentPiece);
            currentPiece.setCoordinate(new Coordinate(x, y));
            this.addPiece(currentPiece,currentPiece.getCoordinate());
        }
    }

    public void moveLeft() {
        int x = currentPiece.getCoordinate().x-1;
        int y = currentPiece.getCoordinate().y;
        if(isPlaceable(currentPiece, new Coordinate(x, y))){
            this.removePiece(currentPiece);
            currentPiece.setCoordinate(new Coordinate(x, y));
            this.addPiece(currentPiece,currentPiece.getCoordinate());
        }
    }

    public void moveDown() {
        int x = currentPiece.getCoordinate().x;
        int y = currentPiece.getCoordinate().y+1;
        if(isPlaceable(currentPiece, new Coordinate(x, y))){
            this.removePiece(currentPiece);
            currentPiece.setCoordinate(new Coordinate(x, y));
            this.addPiece(currentPiece, currentPiece.getCoordinate());
            moveDown();
        }
        else
            return;
    }

    public void rotate() {
        Piece coPiece = currentPiece.copy();
        int[][] rotated = rotate(coPiece.getShape());
        coPiece.setShape(rotated);
        if(isPlaceable(coPiece, coPiece.getCoordinate())){
            removePiece(currentPiece);
            currentPiece.setShape(rotated);
            addPiece(currentPiece,currentPiece.getCoordinate());
        }
    }

    public static int[][] rotate(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] rotatedMatrix = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                rotatedMatrix[j][rows - 1 - i] = matrix[i][j];
            }
        }

        return rotatedMatrix;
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