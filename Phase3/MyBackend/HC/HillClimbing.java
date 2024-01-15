package Phase3.MyBackend.HC;

import java.util.*;
public class HillClimbing {

    int[][][] initialSolution;
    
    int countA = 0, countB = 0, countC = 0, countL = 0, countP = 0, countT = 0;
    
    public HillClimbing(int[][][] initSolution){
        this.initialSolution = initSolution;
    }



    public int[][][] hillClimbing(int iterations) {
        int[][][] currentSolution = initialSolution;
        int currentScore = evaluate(currentSolution);

        for (int iteration = 0; iteration < iterations; iteration++) {

            List<int[][][]> neighbors = generateNeighbors(currentSolution);

            for (int[][][] neighbor : neighbors) {
                int neighborScore = evaluate(neighbor);
                
                if (neighborScore > currentScore) {
                    currentSolution = neighbor;
                    currentScore = neighborScore;
                }
            }
        }

        return currentSolution;
    }

    

    // Generate neighboring solutions for hill climbing
    private List<int[][][]> generateNeighbors(int[][][] currentSolution) {
        // Implement logic to generate neighboring solutions
        // This could involve swapping parcels, moving parcels, or other local changes
        

        return new ArrayList<>();
    }


    public int evaluate(int[][][] finalContainer) {

        
        countA = 0; countB = 0; countC = 0; countL = 0; countP = 0; countT = 0;
        for (int i = 0; i < finalContainer.length; i++) {
            for (int j = 0; j < finalContainer[0].length; j++) {
                for (int j2 = 0; j2 < finalContainer[0][0].length; j2++) {

                    if(finalContainer[i][j][j2] == 0) 
                        continue;

                    else
                        count(finalContainer[i][j][j2]);
                }
            }
        }
        // System.out.println("L "+countL + " P " + countP+" T "+ countT+" ");
        countA /= 16; countB /= 24 ;countC /= 27; countL /= 5; countP /= 5; countT /= 5;
        // System.out.println("L "+countL + " P " + countP+" T "+ countT+" ");
        int total = (countA*3) +( countB*4 )+ (countC*5 )+ (countL*3)+(countP*4)+ (countT*5);
        return total;
    }


    private void count(int i){

        switch (i) {
                        case 1:
                            countA++;
                            break;
                        case 2:
                            countB++;
                            break;
                        case 3:
                            countC++;
                            break;
                        case 4:
                            countL++;
                            break;
                        case 5:
                            countP++;
                            break;
                        case 6:
                            countT++;
                            break;
        }
    }
    
    
    public static void main(String[] args) {
        // Initialize your cargo space and parcels
        int[][][] initialSolution = initializeCargoSpace();
        
        // Run hill climbing algorithm
        int[][][] finalSolution = hillClimbing(initialSolution, 1000);

        // Display or analyze the final solution
        displaySolution(finalSolution);
    }

    // Implement initialization logic based on your problem
    private static int[][][] initializeCargoSpace() {
        // ...
        return new int[0][0][0];
    }

    // Implement logic to display or analyze the final solution
    private static void displaySolution(int[][][] finalSolution) {
        // ...
    }
}
