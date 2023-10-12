package Solvers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import DataConstructor.PentominoDatabase;

public class DancingLinks extends ISolver {

    public DancingLinks(int width,int height,char[] input){
        super(width, height, input);
    }

    
    @Override
    public boolean search() {
        List<int[]> matrix = allPentominoMatrix();
        int[] result = new int[matrix.get(0).length] ;
        Set<Integer> pentIDs = new HashSet<>();
        for (Integer integer : map.values()) {
            pentIDs.add(integer);
        }
        if(algorithmX(matrix, result,pentIDs, 0)){
            System.out.println("Done and true");
            return true;
        }
            
        else System.out.println(false);
        
        return false;
    }

<<<<<<< HEAD
//     boolean search(int[][] matrix, List<Integer> solution) {
//     if (isMatrixEmpty(matrix)) {
//         // All constraints are satisfied, a solution is found
//         return true;
//     }

//     // Choose a column (constraint) to cover
//     int column = selectColumn(matrix);

//     // Iterate through rows that satisfy the chosen column
//     for (int row = 0; row < matrix.length; row++) {
//         if (matrix[row][column] == 1) {
//             // Try placing a pentomino in this row
//             solution.add(row);

//             // Cover columns related to the current row
//             coverColumns(matrix, row);

//             // Recursively search for the next part of the solution
//             if (search(matrix, solution)) {
//                 return true;  // Solution found
//             }

//             // Backtrack by uncovering columns and rows
//             solution.remove(solution.size() - 1);
//             uncoverColumns(matrix, row);
//         }
//     }

//     return false;  // No solution found
// }

    

// // Method to select the column (constraint) to cover
// private int selectColumn(int[][] matrix) {

//     // Implement your logic to choose the next column to cover here
//     // Typically, you'd choose the column with the fewest 1s in it to minimize branching
//     // Return the index of the selected column
//     return -1; // Placeholder, replace with your logic
// }

// // Method to cover columns related to a selected row
// private void coverColumns(int[][] matrix, int row) {
//     // Implement logic to cover columns related to the selected row
//     // Iterate through the columns (constraints) in the row
//     // For each column, set matrix[row][column] to 0, and update other rows as needed
// }

// // Method to uncover columns related to a selected row
// private void uncoverColumns(int[][] matrix, int row) {
//     // Implement logic to uncover columns related to the selected row
//     // Iterate through the columns (constraints) in the row
//     // For each column, set matrix[row][column] back to 1, and update other rows as needed
// }

// // Method to check if the matrix is empty (all constraints satisfied)
// private boolean isMatrixEmpty(int[][] matrix) {
//     // Implement your logic to check if the matrix is empty (no 1s left)
//     // Return true if all constraints are satisfied, false otherwise
//     return false; // Placeholder, replace with your logic
// }

    private static int[][] rows; // 2D board representation
    
=======
>>>>>>> 052d3ec0c8034ea93a08e8f42086b864a767eb43

    public int[] boardToSingleRow(int[][] piece, int pentominoID,int x,int y) {
        int[] row  = new int[WIDTH*HEIGHT];
        
        emptyBoard();
        int[][] copyBoard = copyBoard();
        if(piece.length<=WIDTH&&x>=0&&piece[0].length<=HEIGHT&&y>=0&&isPlaceable(piece, pentominoID, x, y))
            copyBoard= addPiece(copyBoard, piece, pentominoID, x, y);
        
            
        int index = 0;
        for (int i = 0; i < copyBoard[0].length; i++) {
            for (int j = 0; j < copyBoard.length; j++) {
                
                if(copyBoard[j][i] == pentominoID)
                    row[index] = 1;
                index++;
            }
        }
        return row;

    }

   

    public List<int[]> allPentominoMatrix(){
        int[] pentIDs = getPentIDs();
        List<int[]> rows = new ArrayList<>();

        
        for (int id : pentIDs) {
            

            int mutations = PentominoDatabase.data[id].length; 
            for (int mutation = 0; mutation < mutations; mutation++) {
                int[][] piece = PentominoDatabase.data[id][mutation];
                for (int y = 0; y < HEIGHT; y++) {
                    for (int x = 0; x < WIDTH; x++) {
                        emptyBoard();
                        int[][] copyBoard;
                        if(piece.length<=WIDTH-x && piece[0].length<=HEIGHT-y){
                            copyBoard = addPiece(field, piece, id, x, y);
                            int [] row = new int[(HEIGHT*WIDTH)+1];
                            row[0] = id;
                            int index = 1;
                            for (int i = 0; i < copyBoard.length; i++) {
                                for (int j = 0; j < copyBoard[0].length; j++) {
                
                                    if(copyBoard[i][j] == id)
                                        row[index] = 1;
                                    index++;
                                }
                            }
                            rows.add(row);
                            
                        }
                    }   
                }
            }
        }
        // int[][] matrix = new int[rows.size()][];
        // for (int i = 0; i < matrix.length; i++) {
        //     matrix[i] = rows.get(i);
        // }
        
        return rows;
    }

    public static void main(String[] args) {
        DancingLinks d =    new DancingLinks(6, 5, new char[] {'P','X','F','V','W','Y'});//,'X','U','V','P','N','F'});
        
        d.search();
        // long time = System.currentTimeMillis();
        // int [][] rows = d.allPentominoMatrix();
        // System.out.println(System.currentTimeMillis()-time);
        
        
    }


    private boolean algorithmX(List<int[]> matrix,int[] result,Set<Integer> setIDS,int index){
         
        // System.out.println(Arrays.toString(result));
            
            int id = matrix.get(index)[0];   
            if(setIDS.isEmpty()&& checkRowFull(result)){
                return true;
            }
            if(!setIDS.contains(id))
                return false;
            for (int[] row : matrix) {
                int[] elements = Arrays.copyOfRange(row, 1,row.length);
                System.out.println("index = " +index+ "\nresults = "+ Arrays.toString(result)); 
                System.out.println("elements = "+ Arrays.toString(elements)); 
                int rowID = row[0];
                if((id!=rowID&& canAdd(elements, result))){
                    int[] newResults = addRows(elements, result);
                    
                    setIDS.remove(matrix.get(index)[0]);
                    
                    
                    if(algorithmX(matrix, newResults, setIDS, index+1)){
                        int indexOfRaw = 0;
                        for (int y = 0; y<HEIGHT;y++) {
                            for (int x = 0; x < WIDTH; x++) {
                                if(newResults[indexOfRaw] == 1)
                                    field[y][x] = matrix.get(index)[0];
                                    
                                indexOfRaw++;
                            }
                        }
                        return true;
                    }
                    setIDS.add(matrix.get(index)[0]);
                    

                }
            }
            int [] newResults = matrix.get(index);
            return false;

    }

    boolean checkRowEmpty(int[] row){
        for (int i : row) {
            if(i!=0)
                return false;
        }

        return true;
    }
    private static boolean checkRowFull(int[] row){
        for (int i = 0; i < row.length; i++) {
            if(row[i]!=1)
                return false;
        }
        return true;
    }

    private static boolean canAdd(int[] row,int[] result){
        for (int i = 0; i < row.length; i++) {

            if((row[i] + result[i] == 2))
                return false;
        }
        return true;
    }

    private static int[] addRows(int[] row,int[] result){
        for (int i = 0; i < row.length; i++) {
            result[i]+= row[i];
        }
        return result;
    }

}



