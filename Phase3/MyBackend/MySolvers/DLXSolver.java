package Phase3.MyBackend.MySolvers;



import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import Phase3.MyBackend.Container;

import static Phase3.Data3D.MyData.*;

/**
 * The DLXSolver class represents a solver for a specific problem using the Dancing Links (DLX) algorithm.
 * It extends the ISolver class and implements the algorithm to solve the exact cover problem using DLX.
 * 
 * The DLXSolver is designed to work with a matrix where each column represents a constraint, and each row
 * represents a potential solution. The goal is to find a combination of rows that satisfies all constraints
 * exactly once.
 * 
 * @author Group 40
 * @version 1.0
 */


public class DLXSolver{
    
    byte[][] matrix;
    ArrayList<Header> headers;
    int[][][] container;
    
    Header firstHeader = new Header();
    Map<Integer,int[][][]> solutions;
    MatrixBuilder matrixBuilder;
    List<Integer> bestSolution;
    String type;
    long startTime = System.currentTimeMillis();
    public DLXSolver(String type) {
        this.type = type;
        headers = new ArrayList<>();
        solutions = new HashMap<>();
        if(type.equals("P"))  matrix = MatrixBuilder.matrixParcels;
        else matrix = MatrixBuilder.matrixPentominos;
        bestSolution = new ArrayList<>();
        createDLXStructure();
    }



    public DLXSolver(String type,List<Integer> indexes){
        this.type = type;
        headers = new ArrayList<>();
        solutions = new HashMap<>();
        if(type.equals("P")){
            for (int i = 0; i < MatrixBuilder.parcels.size(); i++) {
                Collections.swap(MatrixBuilder.parcels,i,indexes.get(i));
            }
            matrix = MatrixBuilder.to2dMatrix(MatrixBuilder.parcels);
            MatrixBuilder.parcels = new ArrayList<>(MatrixBuilder.parcelsCopy);
        }
         
        else{
            
            for (int i = 0; i < MatrixBuilder.pentominos.size(); i++) {
                Collections.swap(MatrixBuilder.pentominos,i,indexes.get(i));
            }
            matrix = MatrixBuilder.to2dMatrix(MatrixBuilder.pentominos);
            MatrixBuilder.pentominos = new ArrayList<>(MatrixBuilder.pentominosCopy);
        } 

        bestSolution = new ArrayList<>();
        createDLXStructure();
    }


    /**
     * Creates the DLX data structure to represent the problem matrix.
     */
    private void createDLXStructure() {
        Header prevHeader = firstHeader;
        for (int i = 0; i < matrix[0].length; i++) {
            Header nextheader = new Header(i);
            headers.add(i, nextheader);
            prevHeader.linkHorizontally(nextheader);
            prevHeader = nextheader;
        }
        for (int i = 0; i < matrix.length; i++) {
            Node prevNode = null;
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] != 0) {
                    Header header = headers.get(j);
                    Node node = new Node(i, header);
                    header.size++;
                    if (prevNode == null) {
                        prevNode = node;
                    }
                    header.up.linkVertically(node);
                    prevNode.linkHorizontally(node);
                }
            }
        }
    }

    
   
    private void solveBest() {
        if (firstHeader.right == firstHeader) {
           
                getFinalField(bestSolution);
           
            return;
        }

        Header h = getMinHeader();
        h.unlink();
        for (Node i = h.down; i != h; i = i.down) {
            bestSolution.add(i.rowID);
            for (Node j = i.right; j != i; j = j.right) {
                j.header.unlink();
            }
            solveBest();
            if (System.currentTimeMillis() - startTime >= 1*1000L) {
                return;
            } else {
                // System.out.print("\rloading...");
            }
            bestSolution.remove(bestSolution.size() - 1);
            for (Node k = i.left; k != i; k = k.left) {
                k.header.link();
            }
        }
        h.link();
    }
    

    public void solveBestParcel() {
        
        getFinalField(bestSolution);
        Header h = getMinHeader();
        h.unlink();
        for (Node i = h.down; i != h; i = i.down) {
            bestSolution.add(i.rowID);
            for (Node j = i.right; j != i; j = j.right) {
                j.header.unlink();
            }
            solveBestParcel();
            if (System.currentTimeMillis() - startTime >= 1*700L) {
                getFinalField(bestSolution);
                return;
            } else {
                // System.out.print("\rloading...");
            }
            bestSolution.remove(bestSolution.size() - 1);
            for (Node k = i.left; k != i; k = k.left) {
                k.header.link();
            }
        }
        h.link();
    }
    


    int[][][] finalContainer;
    /**
     * Retrieves the final field representing the solution.
     */
    private void getFinalField(List<Integer> solution) {
        finalContainer = new int[depth][height][width];
        
        for (Integer integer : solution) {
            byte[] row = matrix[integer];
            rowToField(row);
        }
        int val =totalValue(finalContainer);
        solutions.put(val, finalContainer);


    }

    /**
     * Converts a row from the matrix to the final field representation.
     *
     * @param row The row to convert.
     */
    private void rowToField(byte[] row) {
        

        int index = 0;
        
        
        for (int i = 0; i < finalContainer.length; i++) {
            for (int j = 0; j < finalContainer[0].length; j++) {
                for (int k = 0; k < finalContainer[0][0].length; k++) {
                    if (row[index] != 0){
                        finalContainer[i][j][k] = row[index];
                    }
                    index++;
                }
                
            }
        }


    }

    /**
     * Gets the header with the minimum size.
     *
     * @return The header with the minimum size.
     */
    private Header getMinHeader() {
        int minValue = Integer.MAX_VALUE;
        Header minHeader = null;
        for (Header i = (Header) firstHeader.right; i != firstHeader; i = (Header) i.right) {
            if (i.size < minValue) {
                minHeader = i;
                minValue = i.size;
            }
            if (minValue == 0) {
                return minHeader;
            }
        }
        return minHeader;
    }

   

    public boolean solve() {
        if(type.equals("P")) 
            solveBestParcel();
        else
            solveBest();

        return false;
    }


    public int[][][] getSolution() {

       return finalContainer;
    }

    int countA = 0, countB = 0, countC = 0, countL = 0, countP = 0, countT = 0;
    public int totalValue(int[][][] finalContainer) {

        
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
        int total = countA*3 + countB*4 + countC*5 + (countL*3)+(countP*4)+ countT*5;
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

    public int[][][] bestSolution(){
        int i = 0;
        for (Integer value : solutions.keySet()) {
            
            if(value> i) i = value;
            System.out.println(value);
        }
        System.out.println("best value = "+  i+"\n");
        bestValue = i;
        
        container1 = new Container(solutions.get(i));
        System.out.println(container1.usedPieces());
        return solutions.get(i);
    }
    Container container1;

    public String getText(){
        return container1.usedPieces();
    }
    public int getBestValue() {
        int i = 0;
        for (Integer value : solutions.keySet()) {
            
            if(value> i) i = value;
        }
        int[][][] bestSolution = solutions.get(i);
        bestValue = i;
        solutions.clear();
        solutions.put(bestValue, bestSolution);
        
        return bestValue;
    }
    int bestValue;
   
}
