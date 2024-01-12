package Phase3.MyBackend;

import java.util.*;

import Phase3.MyBackend.Pieces.Coordinate3D;
import Phase3.MyBackend.Pieces.Piece3D;

public class Container {
    int[][][] field;

    


    private int width;
    private int height;
    private int depth;
    Set<Character> pieces;
    // Methods
    public Container(int depth ,int height, int width) {
        this.width = width;
        this.height = height;
        this.depth = depth;
        this.field = new int[depth][height][width];
        empty();
        pieces = new HashSet<>();
    }

    public Container(Container container){
        this.width = container.width;
        this.height= container.height;
        this.depth = container.depth;
        for (int i = 0; i < field.length; i++) 
            for (int j = 0; j < field[0].length; j++) 
                for(int k =0; k<field[0][0].length;k++)
                    this.field[i][j][k] = container.field[i][j][k];
    }

    public void empty() {
        for (int i = 0; i < field.length; i++) {
            for (int j = 0; j < field[0].length; j++) {
                for(int k = 0; k < field[0][0].length; k++){
                    field[i][j][k] = -1;
                }
            }
        }
    }

    

    
    public void removePiece3D(Piece3D piece3D) {
        int[][][] shape = piece3D.getShape();

        int x = piece3D.getCoordinate().getX();
        int y = piece3D.getCoordinate().getY();
        int z = piece3D.getCoordinate().getZ();

        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[i].length; j++) {
                for (int k = 0; k < shape[i][j].length; k++) {
                    if(shape[i][j][k]==1)
                        field[x + i][y + j][z+k] =-1;
                }
                
            }
        }
    }

    public void addPiece3D(Piece3D piece3D){
        int[][][] shape = piece3D.getShape();

        int x = piece3D.getCoordinate().getX();
        int y = piece3D.getCoordinate().getY();
        int z = piece3D.getCoordinate().getZ();

        int id = piece3D.getId();

        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[i].length; j++) {
                for (int k = 0; k < shape[i][j].length; k++) {
                    
                
                if(shape[i][j][k]==1)
                    field[x + i][y + j][z+k] =id;
                }
            }
        }
    }

    public boolean addPiece3D(Piece3D piece3D, Coordinate3D c) {
        
        if(isPlaceable(piece3D, c)) return false;
        int[][][] shape = piece3D.getShape();

        int x = piece3D.getCoordinate().getX();
        int y = piece3D.getCoordinate().getY();
        int z = piece3D.getCoordinate().getZ();

        int id = piece3D.getId();

        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[i].length; j++) {
                for (int k = 0; k < shape[i][j].length; k++) {
                    if(shape[i][j][k]==1)
                    field[x + i][y + j][z+k] =id;
                }
                
            }
        }
        piece3D.setCoordinate(c);
        return true;
    }

    public int[][][] copyField() {
        int[][][] copyField = new int[field.length][field[0].length][field[0][0].length];
        for (int i = 0; i < field.length; i++) 
            for (int j = 0; j < field[0].length; j++) 
                for(int k =0; k<field[0][0].length;k++)
                    copyField[i][j] = field[i][j];
            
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
    public int getDepth() {
        return depth;
    }
    public void setDepth(int depth) {
        this.depth = depth;
    }

    public int[][][] getField() {
        return field;
    }

    public void setField(int[][][] field) {
        for (int i = 0; i < field.length; i++) 
            for (int j = 0; j < field[0].length; j++) 
                for(int k =0; k<field[0][0].length;k++)
                    this.field[i][j][k] = field[i][j][k];
        
    }


    public Container copy(){
        return new Container(this);
    }

    public int[][][] getCopyField() {
        int[][][] copyField = new int[field.length][field[0].length][field[0][0].length];
    
        for (int i = 0; i < field.length; i++) 
            for (int j = 0; j < field[0].length; j++) 
                for(int k =0; k<field[0][0].length;k++)
                    copyField[i][j][k] = field[i][j][k];
                
        return copyField;
    }

    public boolean isPlaceable(Piece3D piece, Coordinate3D c) {
        int[][][] shape = piece.getShape();
        int depth = shape.length;
        int rows = shape[0].length;
        int cols = shape[0][0].length;
    
        int x = c.getX() , y = c.getY() , z= c.getZ();
        
        // Check if the piece can be added to the specified position on the board
        for (int i = 0; i < depth; i++) {
            
            
            for (int j = 0; j < rows; j++) {
                for (int k = 0; k < cols; k++) {
                    int newX = x + i;
                    int newY = y + j;
                    int newZ = z + k;
                    // Check for out-of-bounds
                    if (newX < 0 || newY < 0|| newZ<0 || newX >= field.length || newY >= field[0].length||newZ >= field[0][0].length) {
                        return false;
                    }
                
                    // Check for collision with occupied cells
                    if (field[newX][newY][newZ] != -1) {
                        return false;
                    }
                }
            }
        }
    
        return true;
    }

    public static void rotate90Counterclockwise(int[][][] piece) {
        int depth = piece.length;
        int rows = piece[0].length;
        int cols = piece[0][0].length;
    
        int[][][] rotatedPiece = new int[depth][cols][rows];
    
        for (int d = 0; d < depth; d++) {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    rotatedPiece[d][cols - 1 - j][i] = piece[d][i][j];
                }
            }
        }
    
        // Copy the rotated piece back to the original piece
        for (int d = 0; d < depth; d++) {
            for (int i = 0; i < cols; i++) {
                for (int j = 0; j < rows; j++) {
                    piece[d][i][j] = rotatedPiece[d][i][j];
                }
            }
        }
    }
    
    public void movePieceToCoordinate(Piece3D piece, Coordinate3D c) {
        Coordinate3D coordinate3d = piece.getCoordinate();
        removePiece3D(piece);
        if(!addPiece3D(piece, c)) addPiece3D(piece, coordinate3d);

    }

    
}