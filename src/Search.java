/**
 * @author Department of Data Science and Knowledge Engineering (DKE)
 * @version 2022.0
 */

 import java.util.Arrays;
import java.util.Random;

/**
 * This class includes the methods to support the search of a solution.
 */
public class Search
{
    public static final int horizontalGridSize = 5;
    public static final int verticalGridSize = 6;
    
    public static final char[] input = { 'W', 'Y', 'I', 'T', 'Z', 'L'};
    
    //Static UI class to display the board
    public static UI ui = new UI(horizontalGridSize, verticalGridSize, 50);

	/**
	 * Helper function which starts a basic search algorithm
	 */
    public static void search()
    {
        // Initialize an empty board
        int[][] field = new int[horizontalGridSize][verticalGridSize];

        emptyBoard(field);
        //Start the basic search
        basicSearch(field);
    }
	
	/**
	 * Get as input the character representation of a pentomino and translate it into its corresponding numerical value (ID)
	 * @param character a character representating a pentomino
	 * @return	the corresponding ID (numerical value)
	 */
    private static int characterToID(char character) {
    	int pentID = -1; 
    	if (character == 'X') {
    		pentID = 0;
    	} else if (character == 'I') {
    		pentID = 1;
    	} else if (character == 'Z') {
    		pentID = 2;
    	} else if (character == 'T') {
    		pentID = 3;
    	} else if (character == 'U') {
    		pentID = 4;
     	} else if (character == 'V') {
     		pentID = 5;
     	} else if (character == 'W') {
     		pentID = 6;
     	} else if (character == 'Y') {
     		pentID = 7;
    	} else if (character == 'L') {
    		pentID = 8;
    	} else if (character == 'P') {
    		pentID = 9;
    	} else if (character == 'N') {
    		pentID = 10;
    	} else if (character == 'F') {
    		pentID = 11;
    	} 
    	return pentID;
    }
	
	/**
	 * Basic implementation of a search algorithm. It is not a bruto force algorithms (it does not check all the posssible combinations)
	 * but randomly takes possible combinations and positions to find a possible solution.
	 * The solution is not necessarily the most efficient one
	 * This algorithm can be very time-consuming
	 * @param field a matrix representing the board to be fulfilled with pentominoes
	 */
    private static void basicSearch(int[][] field){
    	Random random = new Random();
    	boolean solutionFound = false;
		if(isBoardEnough()){
			System.out.println("Board is too small");
			return;
		}
    	
    	while (!solutionFound) {
    		solutionFound = true;
    		
    		//Empty board again to find a solution
			emptyBoard(field);
    		
    		//Put all pentominoes with random rotation/flipping on a random position on the board
    		for (int i = 0; i < input.length; i++) {
    			
    			//Choose a pentomino and randomly rotate/flip it
    			int pentID = characterToID(input[i]);
    			int mutation = random.nextInt(PentominoDatabase.data[pentID].length);
    			int[][] pieceToPlace = PentominoDatabase.data[pentID][mutation];
    		
    			//Randomly generate a position to put the pentomino on the board
    			int x;
    			int y;
    			if (horizontalGridSize < pieceToPlace.length) {
    				//this particular rotation of the piece is too long for the field
    				x=-1;
    			} else if (horizontalGridSize == pieceToPlace.length) {
    				//this particular rotation of the piece fits perfectly into the width of the field
    				x = 0;
    			} else {
    				//there are multiple possibilities where to place the piece without leaving the field
    				x = random.nextInt(horizontalGridSize-pieceToPlace.length+1);
    			}

    			if (verticalGridSize < pieceToPlace[0].length) {
    				//this particular rotation of the piece is too high for the field
    				y=-1;
    			} else if (verticalGridSize == pieceToPlace[0].length) {
    				//this particular rotation of the piece fits perfectly into the height of the field
    				y = 0;
    			} else {
    				//there are multiple possibilities where to place the piece without leaving the field
    				y = random.nextInt(verticalGridSize-pieceToPlace[0].length+1);
    			}
    		
    			//If there is a possibility to place the piece on the field, do it
    			if (x >= 0 && y >= 0) {
	    			addPiece(field, pieceToPlace, pentID, x, y);
	    		} 
    		}
    		//Check whether complete field is filled
    		for (int i = 0; i < field.length; i++) {
				for (int j = 0; j < field[i].length; j++) {
					if(field[i][j]==-1)
						solutionFound =false;
				}
			}
    		

    		
    		if (solutionFound) {
    			//display the field
    			ui.setState(field); 
    			System.out.println("Solution found");
    			break;
    		}
    	}	
    }

	private static boolean isBoardEnough() {
		
		int [][][] allPiece = new int[input.length][][];
		for (int i = 0; i < input.length; i++) {
			int pentID = characterToID(input[i]);
			int mutation = PentominoDatabase.data[pentID].length-1;
			allPiece[i] = PentominoDatabase.data[pentID][mutation];
		}
		int count =0;
		for (int i = 0; i < allPiece.length; i++) {
			for (int j = 0; j < allPiece[i].length; j++) {
				for (int j2 = 0; j2 < allPiece[i][j].length; j2++) {
					count += allPiece[i][j][j2] ;
				}
			}
		}
		
			System.out.println("Max input = " +count);
			System.out.println("Board dimension = " +(horizontalGridSize*verticalGridSize));
		return count > horizontalGridSize*verticalGridSize;
	}

	
	private static void emptyBoard(int[][] field) {
		for (int i = 0; i < field.length; i++) {
			Arrays.fill(field[i],-1);
		}
	}

    
	/**
	 * Adds a pentomino to the position on the field (overriding current board at that position)
	 * @param field a matrix representing the board to be fulfilled with pentominoes
	 * @param piece a matrix representing the pentomino to be placed in the board
	 * @param pieceID ID of the relevant pentomino
	 * @param x x position of the pentomino
	 * @param y y position of the pentomino
	 */
    public static void addPiece(int[][] field, int[][] piece, int pieceID, int x, int y)
    {

		
		if(isPieceAddable(field, piece, pieceID, x, y)){

			for(int i = 0; i < piece.length; i++) // loop over x position of pentomino
        	{
        	    for (int j = 0; j < piece[i].length; j++) // loop over y position of pentomino
        	    {
        	        if (piece[i][j] == 1)
        	        {
        	            // Add the ID of the pentomino to the board if the pentomino occupies this square
        	            field[x + i][y + j] = pieceID;
        	        }
        	    }
        	}

	}
	

    }

	private static boolean isPieceAddable(int[][] field, int[][] piece, int pieceID, int x, int y) {
		int [][] copyField = copyBoard(field);
		
		boolean flag = true;
		for(int i = 0; i < piece.length; i++) // loop over x position of pentomino
        {
            for (int j = 0; j < piece[i].length; j++) // loop over y position of pentomino
            {
                if (piece[i][j] == 1)
                {
                    // Add the ID of the pentomino to the board if the pentomino occupies this square
					
                    copyField[x + i][y + j] += (pieceID+1);
					if(copyField[x + i][y + j] != pieceID)
						flag = false;
					
                }
				
            }
        }
		return flag;
	}

	private static int[][] copyBoard(int[][] field){
		int[][] s = new int[field.length][field[0].length];
		for (int i = 0; i < s.length; i++) {
			
			s[i] = Arrays.copyOf(field[i], field[i].length);
		}
		return s;
	}
	/**
	 * Main function. Needs to be executed to start the basic search algorithm
	 */
    public static void main(String[] args)
    {
		int[][] s = {{0,1,0},
		{1,1,1},
		{0,1,0}
		};

		int [][] ss = copyBoard(s);

		for (int[] is : ss) {
			System.out.println(Arrays.toString(is));
		}
        search();
    }
}