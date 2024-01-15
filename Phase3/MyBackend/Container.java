package Phase3.MyBackend;

import java.util.*;

import Phase3.MyBackend.Pieces.Coordinate3D;
import Phase3.MyBackend.Pieces.Piece3D;

public class Container {
    int[][][] field;

    


    private int width;
    private int height;
    private int depth;
    // Methods
    public Container(int depth ,int height, int width) {
        this.width = width;
        this.height = height;
        this.depth = depth;
        this.field = new int[depth][height][width];
        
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
                    field[i][j][k] = 0;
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
        int x = piece3D.getCoordinate().x;
        int y = piece3D.getCoordinate().y;
        int z = piece3D.getCoordinate().z;
        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[0].length; j++) {
                for (int k = 0; k < shape[0][0].length; k++) {
                    if (shape[i][j][k] == 1) {
                        field[x + i][y + j][k + z] = piece3D.getId();
                    }
                }
            }
        }
    }

    public boolean addPiece3D(Piece3D piece3D, Coordinate3D c) {
        
        if(!isPlaceable(piece3D, c)) return false;
        int[][][] shape = piece3D.getShape();

        int x = c.getX();
        int y = c.getY();
        int z = c.getZ();

        int id = piece3D.getId();
       
        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[0].length; j++) {
                for (int k = 0; k < shape[0][0].length; k++) {
                    if (shape[i][j][k] == 1) {
                        field[z + i][y + j][k + x] = id;
                    }
                }
            }
        }
        piece3D.setCoordinate(c);
        return true;
        
        
    }

    public boolean addPiece3D(Piece3D piece3D, int x, int y, int z) {
        
        if(!isPlaceable(piece3D, x,y,z)) return false;
        int[][][] shape = piece3D.getShape();

        
        int id = piece3D.getId();
       
        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[0].length; j++) {
                for (int k = 0; k < shape[0][0].length; k++) {
                    if (shape[i][j][k] == 1) {
                        field[z + i][y + j][k + x] = id;
                    }
                }
            }
        }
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
        int[][][] copyField = new int[depth][height][width];
    
        for (int i = 0; i < field.length; i++) 
            for (int j = 0; j < field[0].length; j++) 
                for(int k =0; k<field[0][0].length;k++)
                    copyField[i][j][k] = field[i][j][k];
                
        return copyField;
    }

    public boolean isPlaceable(Piece3D piece, Coordinate3D c) {
        int[][][] shape = piece.getShape();
        int x = c.getX() , y = c.getY() , z= c.getZ();

        if(z+shape.length>depth || y+shape[0].length>height || x+shape[0][0].length>width) {
            return false;
        }

        // System.out.println("z+shape.length"+ z+shape.length+ " depth "+depth 
        // + " y+shape[0].length " +y+shape[0].length+" height "+ height + " x+shape[0][0].length "+x+shape[0][0].length +" width "+ width);
        
        for (int i = 0; i < shape.length; i++) { //Length
            for (int j = 0; j < shape[0].length; j++) { //Height
                for (int k = 0; k < shape[0][0].length; k++) { //Width
                    if (z + i < field.length && y + j < field[0].length && x + k < field[0][0].length) {
                        if (shape[i][j][k] == 1 && field[z + i][y + j][x + k] != -1) {
                            return false;
                        }
                    }
                    // else return false;
                }
            }
        }
        return true;
    }

    public boolean isPlaceable(Piece3D piece, int x, int y, int z) {
        int[][][] shape = piece.getShape();
        
        if(z+shape.length>depth || y+shape[0].length>height || x+shape[0][0].length>width) {
            return false;
        }

        // System.out.println("z+shape.length"+ z+shape.length+ " depth "+depth 
        // + " y+shape[0].length " +y+shape[0].length+" height "+ height + " x+shape[0][0].length "+x+shape[0][0].length +" width "+ width);
        
        // for (int i = 0; i < shape.length; i++) { //Length
        //     for (int j = 0; j < shape[0].length; j++) { //Height
        //         for (int k = 0; k < shape[0][0].length; k++) { //Width
                    
        //                 if (shape[i][j][k] == 1 && field[z + i][y + j][x + k] != -1) {
        //                     return false;
        //                 }
                    
        //             // else return false;
        //         }
        //     }
        // }
        return true;
    }

    
    public void movePieceToCoordinate(Piece3D piece, Coordinate3D c) {
        Coordinate3D coordinate3d = piece.getCoordinate();
        removePiece3D(piece);
        if(!addPiece3D(piece, c)) addPiece3D(piece, coordinate3d);

    }

    public String giveUsedPieces(){
        int countA = 0, countB = 0, countC = 0, countL = 0, countP = 0, countT = 0;
        for(int i=0; i<depth; i++){
            for(int j=0; j<height; j++){
                for(int k=0; k<width; k++){
                    if(field[i][j][k] == 0) countA++;
                    else if(field[i][j][k] == 1) countB++;
                    else if(field[i][j][k] == 2) countC++;
                    else if(field[i][j][k] == 3) countL++;
                    else if(field[i][j][k] == 4) countP++;
                    else if(field[i][j][k] == 5) countT++;
                }
            }
        }
        int sumValue = countA/16*3 + countB/24*4 + countC/27*5 + countL/5*3 + countP/5*4 + countT/5*5;
        
        return "";
    }
    
}