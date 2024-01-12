package Phase3.MyBackend.MySolvers;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import Phase3.Data3D.DataBuilder;
import Phase3.Data3D.MyData;
import Phase3.MyBackend.Container;
import Phase3.MyBackend.Pieces.Coordinate3D;
import Phase3.MyBackend.Pieces.Piece3D;
public class MatrixBuilder {
    
    int width, height, depth;
    Piece3D[] input; 
    Container container;
    ArrayList<int[]> solution = new ArrayList<>();
    DataBuilder builder;

    public MatrixBuilder(Container container,Piece3D[] input){
        this.width = container.getWidth();
        this.height = container.getHeight();
        this.depth = container.getDepth();
        this.input = input;
        builder = new DataBuilder();
    }


    
   
      
   
    public int[][] allPentominoMatrix(){
        int[] pentIDs = getPentIDs();
        List<int[]> rows = new ArrayList<>();

        for (int id=0; id<pentIDs.length; id++) {
            
            int mutations =   builder.getDatabase().get(pentIDs[id]).length; // .data[pentIDs[id]].length;
            for (int mutation = 0; mutation < mutations; mutation++) {
                
            
                int[][][] piece = builder.getDatabase().get(pentIDs[id])[mutation];
                
                for (int z = 0; z < depth; z++) {
                    for (int y = 0; y < height; y++) {
                        for (int x = 0; x < width; x++) {

                            container.empty();

                            Piece3D p = new Piece3D(piece,id,'d',new Coordinate3D(x, y, z),1);
                            if(container.addPiece3D(p, p.getCoordinate())){
                            
                                int [] row = new int[(width*height*depth)+pentIDs.length];
                                int index = 0;

                                for (int i = 0; i <pentIDs.length; i++) {

                                    if(id == i)
                                        row[i] = 1;
                                    else 
                                        row[i] = 0;
                                    index++;
                                }

                            for (int i = 0; i < container.getField().length; i++) {
                                for (int j = 0; j < container.getField()[0].length; j++) {
                                    for (int k = 0; k < container.getField()[0][0].length; k++) {
                                        
                                    
                                        if(container.getField()[i][j][k] != -1)
                                            row[index] = 1;
                                        else
                                            row[index] = 0;
                                        index++;
                                    }
                                }
                            }
                            
                            

                            rows.add(row);
                            
                            // System.out.println(Arrays.toString(row));
                            
                        }   
                    }
                }
            }
        }
    }
        int[][] matrix = new int[rows.size()][];
        for (int i = 0; i < matrix.length; i++) {
            matrix[i] = rows.get(i);
        }
        
       return matrix;
    }
   
        


    

    private int[] getPentIDs() {
        int[] pentIDs = new int[input.length];
        for (int i = 0; i < pentIDs.length; i++) {
            pentIDs[i] = input[i].getId();
        }
        return pentIDs;
    }






}






