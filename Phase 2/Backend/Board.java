import Backend.Coordinate;
import Backend.Piece;

public class Board {
    private int width;
    private int height;
    private int[][] field; // Change the size of it
    private Piece currentPiece;
    private Piece nextPiece;

    // Methods
    public Board(int width, int height) {
        this.width=width;
        this.height=height;
        this.field=new int[height][width];
        

    }

    private void emptyBoard(int[][] useBoard,int width,int height) {
        for(int i=0;i<width;i++){
            for(int j=0;j<height;j++){
                useBoard[i][j]=-1;
            }
        }

    }

    protected void clearRow() {

    }

    private void gravity(int[][] Board,int[][] shape,int x,int y) {
        



    }

    

    protected void removePiece(Piece piece) {

    }

    protected void addPiece(Piece piece,Coordinate c)
    {int plength=piece.getShape().length;
     int pwidth=piece.getShape()[0].length;
     int ID=piece.getId();
     int i= c.y;
     int j=c.x;
			for(i = 0; i < plength; i++) // loop over x position of pentomino
        	{
        	    for (j = 0; j < pwidth; j++) // loop over y position of pentomino
        	    {
        	        if (piece.getShape()[i][j] == 1)
        	        {
        	            // Add the ID of the pentomino to the board if the pentomino occupies this square
        	            field[i + c.x][j + c.y] = ID;
        	        }
        	    }
        	}
	}

    protected int[][] copyField() {
        int[][] copyField=new int[field.length][field[0].length];
        for(int i=0;i<field.length;i++){
            for(int j=0;j<field[0].length;j++){
                copyField[i][j]=field[i][j];
            }
        }
        return copyField;

    }

    public void moveRight(int[][] field,int[][] shape) {


    }


    protected boolean isPlaceable(Piece piece,Coordinate c) {
        int x = c.x;
        int y= c.y;
        int ID=piece.getId();
        int pLength = piece.getShape().length;
        int pHeight = piece.getShape()[0].length;
		// Create a copy of the board to simulate placing the piece.
		boolean hor = pLength <= field.length - x;
		boolean ver = pHeight <= field[0].length - y;
		if(!hor||!ver)
			return false;
		int [][] copyField = copyField();


		for(int i = 0; i < pHeight; i++) // loop over x position of pentomino
        {
            for (int j = 0; j < pLength; j++) // loop over y position of pentomino
            {
                if (field[x][y] == 1)
                {
                    // Add the ID of the pentomino to the board if the pentomino occupies this square
                    copyField[x + i][y + j] += (ID+1);
					if(copyField[x + i][y + j] != ID)
						return false;
                }
            }
        }
		return true;
	}


    public void moveLeft() {

    }

    public void moveDown() {
    int x = currentPiece.getCoordinate().x;
    int y = currentPiece.getCoordinate().y;
    int nextY = y + 1;
    Coordinate newCoordinate = new Coordinate(x, y);
    if(!isPlaceable(currentPiece, newCoordinate)){
        // dont move it down
    }else{
       removePiece(currentPiece);
       addPiece(currentPiece, newCoordinate);
    }
    }
        

    public void  rotate()
    {int pLength = piece.getShape().length;
     int pHeight = piece.getShape()[0].length;
        int [][] tempData1 = new int[data.length][data[0].length];
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                tempData1[i][j]=data[i][j];
            }
        }

        //do it for the amount of times it needs to be rotated
        for(int k=0;k<rotation;k++) {
            //make a matrix of the same size
            int[][] tempData2 = new int[tempData1.length][tempData1[0].length];
            //rotate it once and put it in tempData
            for (int i = 0; i < tempData1.length; i++) {
                for (int j = 0; j < tempData1[i].length; j++) {
                    tempData2[i][j] = tempData1[j][tempData1.length - i - 1];
                }
            }
            //put it back in the starting matrix so you can do it again
            for (int i = 0; i < tempData1.length; i++) {
                for (int j = 0; j < tempData1[i].length; j++) {
                    tempData1[i][j] = tempData2[i][j];
                }
            }
        }
        return tempData1;
    }


}