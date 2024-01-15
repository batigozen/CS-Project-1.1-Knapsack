package Phase3.MyBackend.MySolvers;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import Phase3.MyBackend.Container;
import Phase3.MyBackend.Pieces.Piece3D;
import Phase3.MyBackend.Pieces.Parceles.AParcel;
import Phase3.MyBackend.Pieces.Parceles.BParcel;
import Phase3.MyBackend.Pieces.Parceles.CParcel;
import Phase3.MyBackend.Pieces.Pentominos.LPent;
import Phase3.MyBackend.Pieces.Pentominos.PPent;
import Phase3.MyBackend.Pieces.Pentominos.TPent;


public class MatrixBuilder {
    
    int width, height, depth;
    List<Piece3D> input; 
    Container container;

    public MatrixBuilder(Container container,String type){
        this.width = container.getWidth();
        this.height = container.getHeight();
        this.depth = container.getDepth();
        this.input = new ArrayList<>();
        if(!type.equalsIgnoreCase("P")){
            input.add(new PPent());
            input.add(new TPent());
            input.add(new LPent());
        }
        else{
            input.add(new AParcel());
            input.add(new BParcel());
            input.add(new CParcel());
            
        }
        
        this.container= container;
    }


    
    public byte[][] allPentominoMatrix() {
        System.out.println(input.size());
        List<byte[]> rows = new ArrayList<>();
        Container originalContainer = new Container(depth, height, width);
    
        // Iterate over each piece
        for (Piece3D piece : input) {
            // Iterate over each mutation of the piece
            for (int[][][] mutation : piece.getAllPossibilities()) {
                piece.setShape(mutation);
                // Iterate over each position in the container
                for (int z = 0; z < depth; z++) {
                    for (int y = 0; y < height; y++) {
                        for (int x = 0; x < width; x++) {
                            
                            // Reset the container to its original state
                            originalContainer.empty();
                            // Attempt to add the piece to the container at the current position
                            if (originalContainer.addPiece3D(piece, x, y, z)) {
                                byte[] row = new byte[(width * height * depth)];
                                int index = 0;
                                
                                // Encode the state of the container in the row
                                for (int i = 0; i < depth; i++) {
                                    for (int j = 0; j < height; j++) {
                                        for (int k = 0; k < width; k++) {
                                            if(originalContainer.getField()[i][j][k] != 0)
                                                row[index] = (byte) piece.getId();
                                            
                                            index++;
                                        }
                                    }
                                }
                                rows.add(row);
                            }
                        }
                    }
                }
            }
        }

        // Collections.reverse(rows);
        // Convert the list of rows to a 2D array
            byte[][] matrix = new byte[rows.size()][];
            for (int i = 0; i < matrix.length; i++) {
                matrix[i] = rows.get(i);
            }
        System.out.println(rows.size());
        return matrix;
    }
    
    
     
    public List<byte[]> shuffled() {
        List<byte[]> rows = new ArrayList<>();
        Container originalContainer = new Container(depth, height, width);
    
        // Iterate over each piece
        for (Piece3D piece : input) {
            // Iterate over each mutation of the piece
            for (int[][][] mutation : piece.getAllPossibilities()) {
                piece.setShape(mutation);
                // Iterate over each position in the container
                for (int z = 0; z < depth; z++) {
                    for (int y = 0; y < height; y++) {
                        for (int x = 0; x < width; x++) {
                            
                            // Reset the container to its original state
                            originalContainer.empty();
                            // Attempt to add the piece to the container at the current position
                            if (originalContainer.addPiece3D(piece, x, y, z)) {
                                byte[] row = new byte[(width * height * depth)];
                                int index = 0;
                                
                                // Encode the state of the container in the row
                                for (int i = 0; i < depth; i++) {
                                    for (int j = 0; j < height; j++) {
                                        for (int k = 0; k < width; k++) {
                                            if(originalContainer.getField()[i][j][k] != 0)
                                                row[index] = (byte) piece.getId();
                                            
                                            index++;
                                        }
                                    }
                                }
                                rows.add(row);
                            }
                        }
                    }
                }
            }
        }

        Collections.shuffle(rows);
        // Convert the list of rows to a 2D array
        
        return rows;
    }
    
   
    
        


    

    





}






