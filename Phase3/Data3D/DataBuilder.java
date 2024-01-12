
/*
 * Notes:
 * I DON'T HAVE THE ROTATIONS, JAN HAVE IT.
 * ON THIS FILE YOU CAN FIND THE FLIPS COMPLETED
 * TO TEST IT, CHECK THE TestFlips.java FILE
 * LASTLY, I WILL UPGRADE THE makeDatabase METHOD LATER AND SEND IT TO YOU
 */
package Phase3.Data3D;

import java.io.PrintWriter;
import java.util.ArrayList;

public class DataBuilder {

    int[][][][] basicDatabase;



    public DataBuilder() {
        initBasicDatabase();
        build();

    }

    public void initBasicDatabase() {
        basicDatabase = MyData.PENTOMINOS; // Directly assign the 3D pentominos
    }

    /**
     * Flip the 3D matrix along the XY plane
     */
    public static int[][][] flipXY(int[][][] data) {
        int zLength = data.length;
        int yLength = data[0].length;
        int xLength = data[0][0].length;
        int[][][] flippedData = new int[zLength][yLength][xLength];

        for (int z = 0; z < zLength; z++) {
            for (int y = 0; y < yLength; y++) {
                for (int x = 0; x < xLength; x++) {
                    flippedData[z][y][x] = data[z][yLength - 1 - y][x];
                }
            }
        }
        return flippedData;
    }

    /**
     * Flip the 3D matrix along the YZ plane
     */
    public static int[][][] flipYZ(int[][][] data) {
        int zLength = data.length;
        int yLength = data[0].length;
        int xLength = data[0][0].length;
        int[][][] flippedData = new int[zLength][yLength][xLength];

        for (int z = 0; z < zLength; z++) {
            for (int y = 0; y < yLength; y++) {
                for (int x = 0; x < xLength; x++) {
                    flippedData[z][y][x] = data[z][y][xLength - 1 - x];
                }
            }
        }
        return flippedData;
    }

    /**
     * Flip the 3D matrix along the XZ plane
     */
    public static int[][][] flipXZ(int[][][] data) {
        int zLength = data.length;
        int yLength = data[0].length;
        int xLength = data[0][0].length;
        int[][][] flippedData = new int[zLength][yLength][xLength];

        for (int z = 0; z < zLength; z++) {
            for (int y = 0; y < yLength; y++) {
                for (int x = 0; x < xLength; x++) {
                    flippedData[z][y][x] = data[zLength - 1 - z][y][x];
                }
            }
        }
        return flippedData;
    }

    static void printData(int[][][] data) {
        for (int[][] layer : data) {
            for (int[] row : layer) {
                for (int cell : row) {
                    System.out.print(cell + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }

    public ArrayList<int[][][][]> database = new ArrayList<>();

    public void makeDatabase() {
        // do it for every piece of the basic database
        for (int i = 0; i < basicDatabase.length; i++) {
            // make a piece with maximal number of mutations and space
            int[][][][] tempDatabase = new int[20][][][];

            // Process the 3D shapes here
            // Note: You need to define the logic for processing 3D shapes as per your
            // requirements

            // add the found pieces of just one basic piece to the database
            database.add(tempDatabase);
        }
    }

    public void build() {
        makeDatabase();
        try {
            PrintWriter writer = new PrintWriter("pentominos3D.csv", "UTF-8");

            for (int i = 0; i < database.size(); i++) {
                for (int j = 0; j < database.get(i).length; j++) {
                    writer.print(i + "," + j + "," + database.get(i)[j].length + "," + database.get(i)[j][0].length);

                    for (int k = 0; k < database.get(i)[j].length; k++) {
                        for (int l = 0; l < database.get(i)[j][k].length; l++) {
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
        } catch (Exception e) {
            System.out.println("error");
            e.printStackTrace();
        }
    }

    public ArrayList<int[][][][]> getDatabase() {
        return database;
    }
    
}