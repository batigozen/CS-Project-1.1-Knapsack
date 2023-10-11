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



