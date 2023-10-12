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

import DataConstructor.PentominoBuilder;
import DataConstructor.PentominoDatabase;

/**
 * This class includes the methods to support the search of a solution.
 */
public class Backtracking extends ISolver
{
    public Backtracking(int WIDTH, int HEIGHT, char[] INPUT) {
		super(WIDTH, HEIGHT, INPUT);

	}
	
    
   
    boolean flage = true;
	
	private Map<String,Boolean> memo = new HashMap<>();
	/**
	 * Helper function which starts a basic search algorithm
	 */
    public boolean search(String solverName)
    {
        // Initialize an empty board
		outerloop:
		while(flage){

		
        emptyBoard(field);
		if(isBoardEnough()){
			System.out.println("Piece can't cover the board");
			
			
			return false;
		}
        // Start the basic search
        // basicSearch(field);
		List<Character> inp = new ArrayList<>();
		for (int i = 0; i <INPUT.length; i++) {
			inp.add(INPUT[i]);
		}
		
		if(solverName.equalsIgnoreCase("bad")){
			if(!badBacktracking(inp)){
				System.out.println("not solvable");
				return false; 
	   		}
		}
		else if(solverName.equalsIgnoreCase("good")){
			if(!goodBacktracking(inp,memo)){
				System.out.println("not solvable");
				return false; 
	   		}
		}
		else {
			if (!bestBacktracking(inp,memo)){
				System.out.println("not solvable");
				return false; 
	   		}
		}
		Thread timerThread = new Thread(() -> {
            try {
                Thread.sleep(60000); // 1 minute1
                System.out.println("Execution time exceeded 1 minute1. Stopping the program.");
				flage = false;
				
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        timerThread.start();
	}
		return true;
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



	private boolean bestBacktracking(List<Character> input, Map <String, Boolean>memo) {
		if(!flage)
			return false;
		String myField = fieldToString(field); 
		String reversField = new StringBuilder(myField).reverse().toString();
		int[][] flipdBoardHor = PentominoBuilder.verticalFlip(field);
		String flipedStateHor = fieldToString(flipdBoardHor);
		int[][] flipdBoardVer = PentominoBuilder.verticalFlip(field);
		String flipedStateVer = fieldToString(flipdBoardVer);
		
		if(memo.containsKey(myField))
			return memo.get(myField);
		if(memo.containsKey(flipedStateHor))
			return memo.get(flipedStateHor);
		if(memo.containsKey(flipedStateVer))
			return memo.get(flipedStateVer);
		if(memo.containsKey(reversField))
			return memo.get(reversField);
		if (isBoardFull()&&input.isEmpty()) {
			memo.put(myField, true);
			memo.put(reversField, true);
			memo.put(flipedStateHor, true);
			memo.put(flipedStateVer, true);
			return true;  // All pentominoes placed successfully
		}
		if(!isFloodFill(field)){
			memo.put(myField,false);
			memo.put(reversField, false);
			memo.put(flipedStateHor, false);
			memo.put(flipedStateVer, false);
			return false;
		}
		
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
							Character temp = input.remove(0);
							String state = fieldToString(field);
							
							String reversState =new StringBuilder(state).reverse().toString();
							int[][] flip= PentominoBuilder.verticalFlip(field);
							String fliped = fieldToString(flip);
							if (bestBacktracking(input, memo) && flage) {
								memo.put(state,true );
								memo.put(reversState,true);
								memo.put(fliped, true);

								return true;
							}

							input.add(0,temp);
							removePiece(field,pieceToPlace, pentID,x,y);
							
						}
						
				}
			}
		}
		memo.put(myField,false);
		memo.put(reversField,false);
		memo.put(flipedStateHor , false);
		memo.put(flipedStateVer , false);
		return false;  // No solution found
	}

	
	
	private boolean badBacktracking(List<Character> input) {
		
		if(!flage)
			return false;
		if (isBoardFull()) {
			
			return true;  // All pentominoes placed successfully
		}
		
		
		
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
							Character temp = input.remove(0);
							
							if (badBacktracking(input)&&flage) {
								
								return true;
							}

							input.add(0,temp);
							removePiece(field,pieceToPlace, pentID,x,y);
							
						}
						
				}
			}
		}
		
		return false;  // No solution found
	}

	
	private boolean goodBacktracking(List<Character> input, Map <String, Boolean>memo) {
		String myField = fieldToString(field); 
		String reversField = new StringBuilder(myField).reverse().toString();
		int[][] flipdBoardHor = PentominoBuilder.verticalFlip(field);
		String flipedStateHor = fieldToString(flipdBoardHor);
		int[][] flipdBoardVer = PentominoBuilder.verticalFlip(field);
		String flipedStateVer = fieldToString(flipdBoardVer);
		
		if(memo.containsKey(myField))
			return memo.get(myField);
		if(memo.containsKey(flipedStateHor))
			return memo.get(flipedStateHor);
		if(memo.containsKey(flipedStateVer))
			return memo.get(flipedStateVer);
		if(memo.containsKey(reversField))
			return memo.get(reversField);
		if (isBoardFull()&&input.isEmpty()) {
			memo.put(myField, true);
			memo.put(reversField, true);
			memo.put(flipedStateHor, true);
			memo.put(flipedStateVer, true);
			return true;  // All pentominoes placed successfully
		}
		
		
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
							Character temp = input.remove(0);
							String state = fieldToString(field);
							
							String reversState =new StringBuilder(state).reverse().toString();
							int[][] flip= PentominoBuilder.verticalFlip(field);
							String fliped = fieldToString(flip);
							if (goodBacktracking(input, memo)) {
								memo.put(state,true );
								memo.put(reversState,true);
								memo.put(fliped, true);

								return true;
							}

							input.add(0,temp);
							removePiece(field,pieceToPlace, pentID,x,y);
							
						}
						
				}
			}
		}
		memo.put(myField,false);
		memo.put(reversField,false);
		memo.put(flipedStateHor , false);
		memo.put(flipedStateVer , false);
		return false;  // No solution found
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

	

	

	

}

