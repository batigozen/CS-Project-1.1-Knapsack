package Phase3.Data3D.Rotating;

import Phase3.Data3D.MyData;
import Phase3.Data3D.MyDataParcels;

public class zAxis {
    

    int[][][][] basicDatabase;
    int[][][][] parcelDatabase;

    public zAxis() {
        initBasicDatabase();
        parcelBasicDatabase();
    }

    public void initBasicDatabase() {
        basicDatabase = MyData.PENTOMINOS; 
    }


    public void parcelBasicDatabase(){
        parcelDatabase = MyDataParcels.PARCELS;
    }


    public static void main(String[] args) {
        rotateAroundZ4(MyDataParcels.PARCELS[2], 2);
    }

     /**
     * Rotate the 3D matrix around the Z-axis
     */
    public static int[][][] rotateAroundZ4(int[][][] data, int rotations) {
        int zLength = data.length;
        int yLength = data[0].length;
        int xLength = data[0][0].length;
        int[][][] rotatedData = data;
    
        for (int r = 0; r < rotations; r++) {
            int[][][] tempData = new int[yLength][xLength][zLength];
            for (int z = 0; z < zLength; z++) {
                for (int y = 0; y < yLength; y++) {
                    for (int x = 0; x < xLength; x++) {
                        tempData[y][x][zLength - 1 - z] = rotatedData[z][y][x];
                    }
                }
            }
            rotatedData = tempData;
            zLength = rotatedData.length;
            yLength = rotatedData[0].length;
            xLength = rotatedData[0][0].length;
    
            // Print the contents of the rotatedData array
            System.out.println("Rotation " + (r + 1) + ":");
            for (int i = 0; i < rotatedData.length; i++) {
                for (int j = 0; j < rotatedData[i].length; j++) {
                    for (int k = 0; k < rotatedData[i][j].length; k++) {
                        System.out.print(rotatedData[i][j][k] + " ");
                    }
                    System.out.println();
                }
                System.out.println();
            }
        }
    
        return rotatedData;
    }
}
