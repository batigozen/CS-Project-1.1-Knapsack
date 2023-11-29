package Phase3.Data3D;

public class DataBuilder {

    
    
    public int[][][] to3D(int[][] shape){
        int[][][] shape3d = new int[5][shape.length][shape[0].length];
        
            for (int j = 0; j < shape3d[0].length; j++) {
                for (int k = 0; k < shape3d[0].length; k++) {
                    shape3d[0][j][k] = shape[j][k];
                }
            }
            return shape3d;
        
    }


    public  int[][][] flipVertically(int[][][] piece) {
        int depth = piece.length;
        int rows = piece[0].length;
        int cols = piece[0][0].length;
        int[][][] flipped = new int[depth][rows][cols];
        for (int d = 0; d < depth; d++) {
            for (int i = 0; i < rows / 2; i++) {
                for (int j = 0; j < cols; j++) {
                    int temp = piece[d][i][j];
                    flipped[d][i][j] = piece[d][rows - 1 - i][j];
                    flipped[d][rows - 1 - i][j] = temp;
                }
            }
        }
        return flipped;
    }

    public int[][][] flipHorizontally(int[][][] piece) {
        int depth = piece.length;
        int rows = piece[0].length;
        int cols = piece[0][0].length;
        int[][][] flipped = new int[depth][rows][cols];
        for (int d = 0; d < depth; d++) {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols / 2; j++) {
                    int temp = piece[d][i][j];
                    flipped[d][i][j] = piece[d][i][cols - 1 - j];
                    flipped[d][i][cols - 1 - j] = temp;
                }
            }
        }
        return flipped;
    }

    public int[][][] rotate90Clockwise(int[][][] piece) {
        int depth = piece.length;
        int rows = piece[0].length;
        int cols = piece[0][0].length;
    
        int[][][] rotatedPiece = new int[depth][cols][rows];
    
        for (int d = 0; d < depth; d++) {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    rotatedPiece[d][j][rows - 1 - i] = piece[d][i][j];
                }
            }
        }
    
        return rotatedPiece;
        
    }


    
    
}
