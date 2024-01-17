package Phase3.MyBackend.MySolvers;


// GreedyWithBacktracking


// Imports
import java.util.*;
import Phase3.MyBackend.Pieces.Coordinate3D;
import Phase3.MyBackend.Pieces.Piece3D;
import Phase3.MyBackend.Pieces.Parceles.AParcel;
import Phase3.MyBackend.Pieces.Parceles.BParcel;
import Phase3.MyBackend.Pieces.Parceles.CParcel;
import Phase3.MyBackend.Pieces.Pentominos.LPent;
import Phase3.MyBackend.Pieces.Pentominos.PPent;
import Phase3.MyBackend.Pieces.Pentominos.TPent;

public class Greedy implements ISolver {

    public double totalValue = 0.0;
    private int[] parcelAmounts; // Testing
    private char[] sorted = { 'A', 'B', 'C', 'L', 'P', 'T' };
    private double[] values = new double[sorted.length];
   


    boolean parcelsOn;
    public Greedy(String type) {
        // Defining pieces and parcels

        if(type.equalsIgnoreCase("P")){ 
            parcelsOn = true;
            parcelAmounts = new int[]{0, 85, 34, 0,0,0};
        }
        else{
            parcelAmounts = new int[]{ 0,0,0,  2, 237, 133};
        }
        
        // Defining the pieces and parcels on the values array
        values[0] = 3;
        values[1] = 4;
        values[2] = 5;
        values[3] = 3;
        values[4] = 4;
        values[5] = 5;
    }


    public void setParcelAmounts(int[] parcelAmounts) {
        for (int i = 0; i < parcelAmounts.length; i++) {
            this.parcelAmounts[i] = parcelAmounts[i];
        }
        
    }


    
    @Override
    public boolean solve(){
        recursiveBacktracking();
        return true;
    }



    public void recursiveBacktracking() {
        

        char[] sorted = createSortedArray();
        for (int z= 0; z < c.getField().length; z++) {
            for (int y = 0; y < c.getField()[0].length; y++) {
                for (int x = 0; x < c.getField()[0][0].length; x++) {
                    if(c.getField()[z][y][x] != 0) continue;
                    for (int l = 0; l < sorted.length; l++) {
                        if (parcelAmounts[l] == 0) {
                            continue;
                        }

                        Piece3D piece3d = getPiece(sorted[l]);
                        int[][][][] allMutations = piece3d.allMutations();
                        for (int[][][] mutation : allMutations) {
                            piece3d.setShape(mutation);
                            if(c.addPiece3D(piece3d,new Coordinate3D(x,y,z))){
                                parcelAmounts[l] -= 1;
                                
                                recursiveBacktracking();
                                
                            }

                        }
                    }
                        
                }
            }
        }

        return ; // Continue backtracking
    }

    
        private Piece3D getPiece(char ParcelType) {
        // This method should return a new instance of the piece based on the type
        switch (ParcelType) {
            case 'A':
                return new AParcel();
            case 'B':
                return new BParcel();
            case 'C':
                return new CParcel();
            case 'L':
                return new LPent();
            case 'P':
                return new PPent();
            case 'T':
                return new TPent();
            default:
                return null;
        }
    }

    /**
     * The method is used to determine which parcel is most valuable and creates a
     * sorted array based on that;
     * meanwhile, the value and amount order is also chaged as same as sorted array.
     * Bubble sort is used in this method since there is only a few of samples
     * 
     * @return the accending char array based on its values
     */

    private char[] createSortedArray() {
        // Create a copy of the 'values' array
        double[] valPerVol = values.clone();

        char tempo;
        double temp;
        int temp2;

        // Perform Bubble Sort
        for (int i = valPerVol.length - 1; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                // Compare adjacent elements based on values
                if (valPerVol[j] < valPerVol[j + 1]) {
                    // Swap values, 'sorted' array elements, and 'parcelAmounts' array elements
                    temp = valPerVol[j];
                    tempo = sorted[j];
                    temp2 = parcelAmounts[j];

                    valPerVol[j] = valPerVol[j + 1];
                    sorted[j] = sorted[j + 1];
                    parcelAmounts[j] = parcelAmounts[j + 1];

                    valPerVol[j + 1] = temp;
                    sorted[j + 1] = tempo;
                    parcelAmounts[j + 1] = temp2;
                }
            }
        }

        // Return the sorted array
        return sorted;
    }

    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        ISolver greedyBot = new Greedy("P");
        greedyBot.solve();
        System.out.println("Max Value: " + ISolver.c.totalValue());
        System.out.println((ISolver.c.usedPieces()));
        System.out.println();
        long endTime = System.currentTimeMillis();
        long timeTaken = endTime - startTime;
        System.out.println("Time taken by greedy algorithm: " + timeTaken/1000 + " seconds");

    }
}