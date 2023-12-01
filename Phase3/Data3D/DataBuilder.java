package Phase3.Data3D;

import java.io.PrintWriter;
import java.util.ArrayList;

public class DataBuilder {

    int[][][][] basicDatabase;
    

    public DataBuilder(){
        initBasicDatabase();

    }
    public void initBasicDatabase(){
        basicDatabase = new int[12][][][];
        for (int i = 0; i < basicDatabase.length; i++) {
            basicDatabase[i] = to3D(MyData.PENTOMINOS[i]);
        }
    }

    
    public int[][][] to3D(int[][] shape){
        int[][][] shape3d = new int[5][shape.length][shape[0].length];
        
            for (int j = 0; j < shape3d[0].length; j++) {
                for (int k = 0; k < shape3d[0][0].length; k++) {
                    shape3d[0][j][k] = shape[j][k];
                }
            }
            return shape3d;
        
    }


    public  int[][][] flipVertically(int[][][] piece) {
        int depth = piece.length;
        int rows = piece[0].length;
        int cols = piece[0][0].length;
        int[][][] flipped = new int[depth][rows][cols];
        for (int d = 0; d < depth; d++) {
            for (int i = 0; i < rows / 2; i++) {
                for (int j = 0; j < cols; j++) {
                    int temp = piece[d][i][j];
                    flipped[d][i][j] = piece[d][rows - 1 - i][j];
                    flipped[d][rows - 1 - i][j] = temp;
                }
            }
        }
        return flipped;
    }

    public int[][][] flipHorizontally(int[][][] piece) {
        int depth = piece.length;
        int rows = piece[0].length;
        int cols = piece[0][0].length;
        int[][][] flipped = new int[depth][rows][cols];
        for (int d = 0; d < depth; d++) {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols / 2; j++) {
                    int temp = piece[d][i][j];
                    flipped[d][i][j] = piece[d][i][cols - 1 - j];
                    flipped[d][i][cols - 1 - j] = temp;
                }
            }
        }
        return flipped;
    }

    public int[][][] rotate90Clockwise(int[][][] piece) {
        int depth = piece.length;
        int rows = piece[0].length;
        int cols = piece[0][0].length;
    
        int[][][] rotatedPiece = new int[depth][cols][rows];
    
        for (int d = 0; d < depth; d++) {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    rotatedPiece[d][j][rows - 1 - i] = piece[d][i][j];
                }
            }
        }
    
        return rotatedPiece;
        
    }


    public ArrayList<int[][][][]> database = new ArrayList<>();
    public void makeDatabase()
    {

        //do it for every piece of the basic database
        for(int i=0;i<basicDatabase.length;i++)
        {
            //make a piece with maximal number of mutations an space
            int[][][][] tempDatabase = new int[20][][][];

            //take a piece of basic database, make it bigger so it fits in the 5*5, rotate it j times, move it to the left upper corner so duplicates will be the same
            for (int j = 0; j < 4; j++) {
                tempDatabase[j] = rotate90Clockwise(basicDatabase[i]);
            }

            //same as above, but flipping it
            for (int j = 0; j < 4; j++) {
                tempDatabase[4 + j] = flipVertically(basicDatabase[i]);
            }
            for (int j = 0; j < 4; j++) {
                tempDatabase[8 + j] = rotate90Clockwise(flipVertically(basicDatabase[i]));
            }

            for (int j = 0; j < 4; j++) {
                tempDatabase[12 + j] = flipHorizontally(basicDatabase[i]);
            }
            for (int j = 0; j < 4; j++) {
                tempDatabase[16 + j] = rotate90Clockwise(flipHorizontally(basicDatabase[i]));
            }
            
            //add the found pieces of just one basic piece to the database
            database.add(tempDatabase);
        }
    }

    public void build(){
        makeDatabase();
        try{
        PrintWriter writer = new PrintWriter("pentominos3D.csv", "UTF-8");

        for(int i = 0; i < database.size(); i++)
        {
            for(int j = 0; j<database.get(i).length; j++)
            {
                writer.print(i + "," + j + "," + database.get(i)[j].length + "," + database.get(i)[j][0].length);

                for(int k = 0; k < database.get(i)[j].length; k++)
                {
                    for(int l = 0; l < database.get(i)[j][k].length; l++)
                    {
                        for (int m = 0; m < database.get(i)[j][k][l].length; m++) {
                            writer.print("," + database.get(i)[j][k][l][m]);
                        System.out.println(database.get(i)[j][k][l][m]);
                        }
                        
                    }
                }

                writer.println();
            }
        }
        writer.close();
    }
    catch(Exception e){
        System.out.println("error");
        e.printStackTrace();
    }
    }


    
    
}
