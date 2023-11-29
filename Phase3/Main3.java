package Phase3;

public class Main3 {



    public static void main(String[] args) {
        // launch(args);
        int[][][] contaner = new int[10][10][10];


        //  flipHorizontally(a);
        // flipHorizontally(a);
        //  flipVertically(a);
        // rotate90Clockwise(a);
        // rotate90Clockwise(a);
        // rotate90Clockwise(a);
        // rotate90Clockwise(a);
        
         for (int i = 0; i < contaner.length; i++) {
            for (int j = 0; j < contaner[i].length; j++) {
                for (int j2 = 0; j2 <contaner[i][j].length; j2++) {
                    System.out.print((int)contaner[i][j][j2]);
                }
                System.out.println();
            }

            System.out.println();
         }
    }    
    
    
    public static void flipDiagonally(int[][][] piece) {
        int depth = piece.length;
        int rows = piece[0].length;
        int cols = piece[0][0].length;
    
        int[][][] flippedPiece = new int[depth][cols][rows];
    
        for (int d = 0; d < depth; d++) {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    flippedPiece[d][j][i] = piece[d][i][j];
                }
            }
        }
    
        // Copy the flipped piece back to the original piece
        for (int d = 0; d < depth; d++) {
            for (int i = 0; i < cols; i++) {
                for (int j = 0; j < rows; j++) {
                    piece[d][i][j] = flippedPiece[d][i][j];
                }
            }
        }
    }
    
    public static void addPieceToBoard(int[][][] board, int[][][] piece, int x, int y, int z) {
        int depth = piece.length;
        int rows = piece[0].length;
        int cols = piece[0][0].length;
    
        // Copy the piece to the specified position on the board
        for (int d = 0; d < depth; d++) {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    int newX = x + i;
                    int newY = y + j;
                    int newZ = z + j;
    
                    if (newX < board.length && newY < board[0].length && newZ < board[0][0].length) {
                        board[newX][newY][newZ] = piece[d][i][j];
                    }
                }
            }
        }
    }
    
    public static void movePieceToCoordinate(int[][][] piece, int x, int y, int z) {
        int depth = piece.length;
        int rows = piece[0].length;
        int cols = piece[0][0].length;
    
        int[][][] movedPiece = new int[depth][rows][cols];
    
        // Initialize the moved piece with zeros
        for (int d = 0; d < depth; d++) {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    movedPiece[d][i][j] = 0;
                }
            }
        }
    
        // Copy the original piece to the specified position
        for (int d = 0; d < depth; d++) {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    if (x + i < depth && y + j < rows && z + j < cols) {
                        movedPiece[x + i][y + j][z + j] = piece[d][i][j];
                    }
                }
            }
        }
    
        // Copy the moved piece back to the original piece
        for (int d = 0; d < depth; d++) {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    piece[d][i][j] = movedPiece[d][i][j];
                }
            }
        }
    }
    public static boolean canAddPieceToBoard(int[][][] board, int[][] piece, int pieceId, int x, int y,int z) {
        int rows = piece.length;
        int cols = piece[0].length;
    
        // Check if the piece can be added to the specified position on the board
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int newX = x + i;
                int newY = y + j;
                
                // Check for out-of-bounds
                if (newX < 0 || newY < 0 || newX >= board.length || newY >= board[0].length) {
                    return false;
                }
    
                // Check for collision with occupied cells
                if (board[newX][newY][z] != -1) {
                    return false;
                }
            }
        }
    
        return true;
    }
    
    public static void addPieceToBoard(int[][][] board, int[][] piece, int pieceId, int x, int y,int z) {
        int rows = piece.length;
        int cols = piece[0].length;
    
        // Check if the piece can be added to the specified position on the board
        if (!canAddPieceToBoard(board, piece, pieceId, x, y,z)) {
            System.out.println("Cannot add the piece to the specified location.");
            return;
        }
    
        // Add the piece to the specified position on the board
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int newX = x + i;
                int newY = y + j;
    
                // Set the piece ID on the board
                board[newX][newY][z] = piece[i][j] == 1 ? pieceId : -1;
            }
        }
    }
    

}
