package Solvers;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import DataConstructor.PentominoDatabase;


public abstract class ISolver {
    final int WIDTH,HEIGHT;
    final char[] INPUT;
    
    int[][] field;
    Map<Character,Integer> map;
	int[] pentIDs;
    
    protected ISolver(final int WIDTH,final int HEIGHT ,final char[] INPUT){

        this.WIDTH = WIDTH;
        this.HEIGHT= HEIGHT;
        this.INPUT = INPUT;
		int blockSize = (WIDTH>12&&HEIGHT>7)?20:50;
        
        field = new int[WIDTH][HEIGHT];
        map =new HashMap<>();
		pentIDs = new int[INPUT.length];
        for (int i = 0; i < INPUT.length; i++) {
			int pentID = characterToID(INPUT[i]);
			pentIDs[i] = pentID;
            map.put(INPUT[i],pentID);
        }

    }

    protected void emptyBoard() {
		for (int i = 0; i < WIDTH; i++) {
			Arrays.fill(field[i],-1);
		}
	}

	protected int[][] copyBoard(){
		int[][] s = new int[WIDTH][field[0].length];
		for (int i = 0; i < s.length; i++) {
			
			s[i] = Arrays.copyOf(field[i], HEIGHT);
		}
		return s;
	}

	protected int[][] copyBoard(int [][] field){
		int[][] s = new int[WIDTH][field[0].length];
		for (int i = 0; i < s.length; i++) {
			
			s[i] = Arrays.copyOf(field[i], HEIGHT);
		}
		return s;
	}

    /**
	 * Get as INPUT the character representation of a pentomino and translate it into its corresponding numerical value (ID)
	 * @param character a character representating a pentomino
	 * @return	the corresponding ID (numerical value)
	 */
  
    protected int characterToID(char character) {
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

    
    protected void addPiece(int[][] piece, int pieceID, int x, int y)
    {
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

	protected int[][] addPiece(int[][] field,int[][] piece, int pieceID, int x, int y)
    {
			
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
			return field;
	}


    
	public void removePiece(int[][] piece, int pieceID, int x, int y)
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


    protected boolean isBoardFull() {
		
		for (int i = 0; i < WIDTH; i++) {
			for (int j = 0; j < HEIGHT; j++) {
				if(field[i][j]==-1)
					return false;
			}
		}
		return true;
	}
	protected boolean isBoardFull(int[][] field) {
		
		for (int i = 0; i < WIDTH; i++) {
			for (int j = 0; j < HEIGHT; j++) {
				if(field[i][j]==-1)
					return false;
			}
		}
		return true;
	}

    protected boolean isPlaceable(int[][] piece, int pieceID, int x, int y) {
		boolean hor = piece.length <= field.length - x;
		boolean ver = piece[0].length <= field[0].length - y;
		if(!hor||!ver)
			return false;
		int [][] copyField = copyBoard();
		
		for(int i = 0; i < piece.length; i++) // loop over x position of pentomino
        {
            for (int j = 0; j < piece[i].length; j++) // loop over y position of pentomino
            {
                if (piece[i][j] == 1)
                {
                    // Add the ID of the pentomino to the board if the pentomino occupies this square
					
                    copyField[x + i][y + j] += (pieceID+1);
					if(copyField[x + i][y + j] != pieceID)
						return false;
					
                }
				
            }
        }
		return true;
	}
	protected boolean isBoardEnough() {
		
		int blocks = INPUT.length *5;

		
			System.out.println("Max INPUT = " +blocks);
			System.out.println("Board dimension = " +(WIDTH*HEIGHT));
		return blocks != WIDTH*HEIGHT;
	}


	abstract public boolean search(String solverName);

	public int[][][] getMutations(int pentID) {
		return PentominoDatabase.data[pentID];
	}
	



    public int getWIDTH() {
        return WIDTH;
    }

    public int getHEIGHT() {
        return HEIGHT;
    }

    public char[] getINPUT() {
        return INPUT;
    }

    

    public int[][] getField() {
        return field;
    }

    public void setField(int[][] field) {
        this.field = field;
    }

    public Map<Character, Integer> getMap   () {
        return map;
    }

    public void setMap(Map<Character, Integer> map) {
        this.map = map;
    }


	public int[] getPentIDs() {
		return pentIDs;
	}
    




}
