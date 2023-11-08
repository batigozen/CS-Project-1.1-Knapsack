package Backend;

public class Board {
    private int width;
    private int height;
    private int[][] field = new int[width][height]; // Change the size of it
    private Piece currentPiece;
    private Piece nextPiece;
    

    // Methods
    public Board(int width, int height) {
        this.width = width;
        this.height = height;
        this.field = new int[height][width];
        emptyBoard();
        
    }

    private void emptyBoard() {
        for (int i = 0; i < field.length; i++) {
            for (int j = 0; j < field[0].length; j++) {
                field[i][j] = -1;
            }
        }
    }

    protected void clearRow(int height, int width, int[][] field) {
        for (int y = 0; y < height; y++) {
            boolean fullLine = true;
            outerloop: 
            for (int x = 0; x < width; x++) {
                if (field[x][y] != -1) {
                    fullLine = false;
                    break outerloop;
                }
            }
            if (fullLine) {
                for (int x = 0; x < width; x++) {
                    for(int z=0;z<width;z--)
                    field[x][y] = -1;
                }
            }
        }

    }

    
   
        // public int[][] checkAndMoveCompletedLines(int[][] field) {
        //     int startLine = -1; 
        //     int numberOfCompletedLines = 0;
    
        //     for (int y = height - 1; y >= 0; y--) {
        //         boolean lineCompleted = true;
        //         for (int x = 0; x < width; x++) {
        //             if (field[x][y] == -1) {
        //                 lineCompleted = false;
        //                 break;
        //             }
        //         }
    
        //         if (lineCompleted) {
        //             if (startLine == -1) {
        //                 startLine = y;
        //             }
        //             numberOfCompletedLines++;
        //         } 
        //         else if (startLine != -1) {
                    
        //             for (int i = startLine; i > y + 1; i--) {
        //                 for (int x = 0; x < width; x++) {
        //                     field[x][i] = field[x][i - numberOfCompletedLines];
        //                 }
        //             }
                    
        //             for (int i = 0; i < numberOfCompletedLines; i++) {
        //                 for (int x = 0; x < width; x++) {
        //                     field[x][i] = -1;
        //                 }
        //             }
        //             startLine = -1;
        //         }
        //     }
        //     return field;
        // }
    



private int fullLine(){
    int i;
    boolean answ;
    for(i=field.length;i>=0;i--){
        answ=true;
        for(int j=0;j<field[0].length;j++){
            if(field[i][j]==-1){
                answ=false;
                break;
            }
        }
        if(answ){
            return i;
        }
    }
    return -1;
    
}


    
    

    // make the piece go down until colision
    private void gravity() {
        int x =  currentPiece.getCoordinate().x;
        int y = currentPiece.getCoordinate().y;
        while(true){
            y++;
            Coordinate newCoordinate = new Coordinate(x,y);
            if(isPlaceable(currentPiece,newCoordinate)){
                removePiece(currentPiece);
                addPiece(currentPiece,newCoordinate);
            }else{break;}
        } 

        int[][] copyField = new int[field.length][field[0].length];

        for (int i = 0; i < field[0].length; i++) {
            for (int j = 0; j < field.length; j++) {
                copyField[i][j] = field[i][j];
            }
        }

        for(int i=index-1;i>=0;i--){
            for(int j=0;j<copyField[0].length;j++){
                copyField[i+1][j]=copyField[i][j];
            }
        }
        for(int j=0;j<copyField[0].length;j++){
            copyField[0][j]=-1;
        } 
        
    } 
    public void runNaiveGravity(){
        for(int i = 0;i<height;i++){
            niveGravity(i);
        }
    }

    protected boolean isPlaceable(Piece piece, Coordinate c) {
        int x = c.x;
        int y = c.y;
        int ID = piece.getId();
        int pLength = piece.getShape().length;
        int pHeight = piece.getShape()[0].length;
        // Create a copy of the board to simulate placing the piece.
        boolean hor = pLength <= field.length - x;
        boolean ver = pHeight <= field[0].length - y;
        if (!hor || !ver)
            return false;
        int[][] copyField = copyField();

        for (int i = 0; i < pHeight; i++) // loop over x position of pentomino
        {
            for (int j = 0; j < pLength; j++) // loop over y position of pentomino
            {
                if (field[x][y] == 1) {
                    // Add the ID of the pentomino to the board if the pentomino occupies this
                    // square
                    copyField[x + i][y + j] += (ID + 1);
                    if (copyField[x + i][y + j] != ID)
                        return false;
                }
            }
        }
        return true;
    }

    protected void removePiece(Piece piece) {
        int[][] shape = piece.getShape();
        Coordinate coordinate = piece.getCoordinate();

        // Loop through the shape of the piece and update the board accordingly
        for (int x = 0; x < shape.length; x++) {
            for (int y = 0; y < shape[0].length; y++) {
                if (shape[x][y] == 1) {
                    // Clear the cell on the board where the piece is located
                    int boardX = coordinate.getX() + x;
                    int boardY = coordinate.getY() + y;
                    field[boardY][boardX] = -1;
                }
            }
        }
    }

    protected void addPiece(Piece piece, Coordinate c) {
        int plength = piece.getShape().length;
        int pwidth = piece.getShape()[0].length;
        int ID = piece.getId();
        int i = c.y;
        int j = c.x;
        for (i = 0; i < plength; i++) // loop over x position of pentomino
        {
            for (j = 0; j < pwidth; j++) // loop over y position of pentomino
            {
                if (piece.getShape()[i][j] == 1) {
                    // Add the ID of the pentomino to the board if the pentomino occupies this
                    // square
                    field[i + c.x][j + c.y] = ID;
                }
            }
        }
    }

    protected int[][] copyField() {
        int[][] copyField = new int[field.length][field[0].length];
        for (int i = 0; i < field.length; i++) {
            for (int j = 0; j < field[0].length; j++) {
                copyField[i][j] = field[i][j];
            }
        }
        return copyField;

    }

    public void moveRight() {
        int x = (currentPiece.getCoordinate().x) + 1;
        int y = (currentPiece.getCoordinate().y);
        Coordinate newCoordinate = new Coordinate(x, y);
        if (isPlaceable(currentPiece, newCoordinate)) {
            removePiece(currentPiece);
            addPiece(currentPiece, newCoordinate);
        }
    }

    public void moveLeft() {
        int x = (currentPiece.getCoordinate().x) - 1;
        int y = (currentPiece.getCoordinate().y);
        Coordinate newCoordinate = new Coordinate(x, y);
        if (isPlaceable(currentPiece, newCoordinate)) {
            removePiece(currentPiece);
            addPiece(currentPiece, newCoordinate);
        }
    }

    public void moveDown() {
        int x = (currentPiece.getCoordinate().x);
        int y = (currentPiece.getCoordinate().y) + 1;
        Coordinate newCoordinate = new Coordinate(x, y);
        if (isPlaceable(currentPiece, newCoordinate)) {
            removePiece(currentPiece);
            addPiece(currentPiece, newCoordinate);
            moveDown();
        }
        return;
    }

    public void rotate() {
        Piece coPiece = currentPiece.copy();
        int[][] rotated = rotate(coPiece.getShape());
        coPiece.setShape(rotated);
        if(isPlaceable(coPiece, coPiece.getCoordinate())){
            removePiece(currentPiece);
            addPiece(coPiece,coPiece.getCoordinate());
        }
    }

    public static int[][] rotate(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] rotatedMatrix = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                rotatedMatrix[j][rows - 1 - i] = matrix[i][j];
            }
        }

        return rotatedMatrix;
    }

public static int[][] checkAndMoveCompletedLines(int[][] field) {
            int startLine = -1; 
            int numberOfCompletedLines = 0;
        int height = field.length;
        int width = field[0].length;
            for (int y = height - 1; y >= 0; y--) {
                boolean lineCompleted = true;
                for (int x = 0; x < width; x++) {
                    if (field[x][y] == -1) {
                        lineCompleted = false;
                        break;
                    }
                }
    
                if (lineCompleted) {
                    if (startLine == -1) {
                        startLine = y;
                    }
                    numberOfCompletedLines++;
                } 
                else if (startLine != -1) {
                    
                    for (int i = startLine; i > y + 1; i--) {
                        for (int x = 0; x < width; x++) {
                            field[x][i] = field[x][i - numberOfCompletedLines];
                        }
                    }
                    
                    for (int i = 0; i < numberOfCompletedLines; i++) {
                        for (int x = 0; x < width; x++) {
                            field[x][i] = -1;
                        }
                    }
                    startLine = -1;
                }
            }
            return field;
        }





    
    public static int[][] findAndMove(int[][] field, int index){

        int[][] copyField = new int[field.length][field[0].length];

        for (int i = 0; i < field[0].length; i++) {
            for (int j = 0; j < field.length; j++) {
                copyField[i][j] = field[i][j];
            }
        }

        for(int i=index-1;i>=0;i--){
            for(int j=0;j<copyField[0].length;j++){
                copyField[i+1][j]=copyField[i][j];
            }
        }
        for(int j=0;j<copyField[0].length;j++){
            copyField[0][j]=-1;
        } 
        return copyField;
    }



  protected int[][] copyField() {
        int[][] copyField = new int[field.length][field[0].length];
        for (int i = 0; i < field.length; i++) {
            for (int j = 0; j < field[0].length; j++) {
                copyField[i][j] = field[i][j];
            }
        }
        return copyField;

    }


    public static void main(String[] args) {
        
        int[][] field1 = {{0,0,0,0,0},
                          {1,1,1,1,1},
                          {2,2,2,2,2},
                          {3,3,3,3,3},
                          {4,4,4,4,4}};
        int [][] field =findAndMove(field1,3);
        for (int i = 0; i < field.length; i++) {
            for (int index = 0; index < field[0].length; index++) {
                System.out.print(field[i][index]+",");
                
            }
            System.out.println();
            
        }
    }
}
