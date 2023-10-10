package Solvers;

/**
 * @author Department of Data Science and Knowledge Engineering (DKE)
 * @version 2022.0
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import DataConstructor.PentominoBuilder;
import DataConstructor.PentominoDatabase;
import GUI.UI;

/**
 * This class includes the methods to support the search of a solution.
 */
public class Backtracking extends ISolver
{
    public Backtracking(int WIDTH, int HEIGHT, char[] INPUT) {
		super(WIDTH, HEIGHT, INPUT);
		//TODO Auto-generated constructor stub
	}
	
    
   
    
	
	private Map<String,Boolean> memo = new HashMap<>();
	/**
	 * Helper function which starts a basic search algorithm
	 */
    public boolean search()
    {
        // Initialize an empty board
        

        emptyBoard(field);
		if(isBoardEnough()){
			System.out.println("Board is too small");
			return false;
		}
        // Start the basic search
        // basicSearch(field);
		List<Character> inp = new ArrayList<>();
		for (int i = 0; i <INPUT.length; i++) {
			inp.add(INPUT[i]);
		}
		
		return backtracking(inp,memo);
			
		
    }
	


	private boolean isFloodFill(int[][] field){
		int[][] copie = copyBoard(field);
		for (int i = 0; i < field.length; i++) {
			for (int j = 0; j < field[0].length; j++) {
				if(field[i][j]==-1)
					if(floodFill(copie,i, j)%5!=0){
						return false;
					}
					
			}
		}
		return true;

	}
	
	
	
	private String fieldToString(int[][] field){
		String s ="";
		for (int i = 0; i < field.length; i++) {
			for (int j = 0; j < field[0].length; j++) {
				s += field[i][j];
			}
		}
		return s;
	}



	private boolean backtracking(List<Character> input, Map <String, Boolean>memo) {
		String myField = fieldToString(field); 
		
		if(memo.containsKey(myField))
			return memo.get(myField);
		if (isBoardFull()&&input.isEmpty()) {
			return true;  // All pentominoes placed successfully
		}
		if(!isFloodFill(field))
			return false;
		
		
		for (int x = 0; x < WIDTH; x++) {
			
			for (int y = 0; y < HEIGHT; y++) {
					
					int pentID = characterToID(input.get(0));
					
					int mutations = PentominoDatabase.data[pentID].length;
					
					for (int mutation = 0; mutation < mutations; mutation++) {
						int[][] pieceToPlace = PentominoDatabase.data[pentID][mutation];
						boolean hor = pieceToPlace.length <= field.length - x;
						boolean ver = pieceToPlace[0].length <= field[0].length - y;
	
						if (hor && ver && isPlaceable(pieceToPlace, pentID, x, y)) {
							addPiece(field, pieceToPlace, pentID, x, y);

							// ui.setState(field);
							Character temp = input.remove(0);
							String state = fieldToString(field);
							
							String reversState =new StringBuilder(state).reverse().toString();
							
							if (backtracking(input, memo)) {
								memo.put(state,true );
								memo.put(reversState,true);
								

								return true;
							}

							input.add(0,temp);
							removePiece(field,pieceToPlace, pentID,x,y);
						}
						
				}
			}
		}
		String state = fieldToString(field);
		String reversState =new StringBuilder(state).reverse().toString();
							
		memo.put(state,false);
		memo.put(reversState,false);
		return memo.get(state);  // No solution found
	}

	
	
	
	
	



	private int floodFill(int[][] field, int x,int y){
		int counter = 0;
		
		
		if(x<0||y<0||x>field.length||y>field[0].length||field[x][y]!=-1)
			return 0;
		field[x][y] = 20;
		counter++;
		
		if(x+1<field.length && field[x+1][y]==-1){
			// copyField[x][y] = 0;
			counter+= floodFill(field, x+1, y);
		} 
		if(x-1>=0 && field[x-1][y]==-1){
			// copyField[x][y] = 0;
			counter+= floodFill(field, x-1, y);
		} 
		if(y+1<field[0].length && field[x][y+1]==-1){
			// copyField[x][y] = 0;
			counter+= floodFill(field, x, y+1);
		} 
		
		if(y-1>=0&& field[x][y-1]==-1){
			// copyField[x][y] = 0;
			counter+= floodFill(field, x, y-1);
		}
		
		return counter;
	}

	

	
	private void emptyBoard(int[][] field) {
		for (int i = 0; i < field.length; i++) {
			Arrays.fill(field[i],-1);
		}
	}

    
	
	public void removePiece(int[][] field, int[][] piece, int pieceID, int x, int y)
    {

			for(int i = 0; i < piece.length; i++) // loop over x position of pentomino
        	{
        	    for (int j = 0; j < piece[i].length; j++) // loop over y position of pentomino
        	    {
        	        if (piece[i][j] == 1)
        	        {
        	            // Add the ID of the pentomino to the board if the pentomino occupies this square
        	            field[x + i][y + j] = -1;

						
        	        }
        	    }
        	}

	
	

    }

	

	private int[][] copyBoard(int[][] field){
		int[][] s = new int[field.length][field[0].length];
		for (int i = 0; i < s.length; i++) {
			
			s[i] = Arrays.copyOf(field[i], field[i].length);
		}
		
		
		return s;
	}
	
}

