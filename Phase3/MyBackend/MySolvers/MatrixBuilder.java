package Phase3.MyBackend.MySolvers;


import java.util.ArrayList;
import java.util.List;

import Phase3.Data3D.DataBuilder;
import Phase3.MyBackend.Container;
import Phase3.MyBackend.Pieces.Coordinate3D;
import Phase3.MyBackend.Pieces.Piece3D;
public class MatrixBuilder {
    
    int width, height, depth;
    List<Piece3D> input; 
    Container container;

    public MatrixBuilder(Container container,List<Piece3D> input){
        this.width = container.getWidth();
        this.height = container.getHeight();
        this.depth = container.getDepth();
        this.input = input;
    }


    
   public int[][] allPentominoMatrix(){

    List<int[]> rows = new ArrayList<>();
    for (Piece3D piece : input) {
        for (int[][][] mutation : piece.getAllPossibilities()) {
            piece.setShape(mutation);
            for (int z = 0; z < depth; z++) {
                for (int y = 0; y < height; y++) {
                    for (int x = 0; x < width; x++) {
                        Container container = new Container(depth, height, width);
                        
                        if(container.addPiece3D(piece, new Coordinate3D(x, y, z))){
                            int [] row = new int[(width*height*depth)+input.size()];
                            int index = 0;
                            for (int i = 0; i <6; i++) {

                                    if(piece.getId() == i)
                                        row[i] = 1;
                                    else 
                                        row[i] = 0;
                                    index++;
                            }

                            for (int i = 0; i < depth; i++) {
                                for (int j = 0; j < height; j++) {
                                    for (int k = 0; k < width; k++) {
                                        
                                    
                                        if(container.getField()[i][j][k] != -1)
                                            row[index] = 1;
                                        else
                                            row[index] = 0;
                                        index++;
                                    }
                                }
                            }
                            rows.add(row);
                            
                        }
                        System.gc();
                    }
                }
            }
        }
    }
    int[][] matrix = new int[rows.size()][];
        for (int i = 0; i < matrix.length; i++) {
            matrix[i] = rows.get(i);
        }
        System.out.println(rows.size());
       return matrix;

   }
      
   
    
        


    

    





}






