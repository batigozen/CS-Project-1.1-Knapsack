public class Board {
    private int width;
    private int height;
    private int[][] field = new int[width][height]; // Change the size of it
    private Piece currentPiece = new Piece();
    private Piece nextPiece = new Piece();

    // Methods
    public Board(int width, int height) {

    }

    private void emptyBoard() {

    }

    protected void clearRow(int height, int width,int[][] field) {
        for(int y = 0; y < height; y++ ){
            boolean fullLine = true;
            outerloop:
            for( int x = 0; x < width; x++ ){
                if(field[x][y] != -1){
                    fullLine = false;
                    break outerloop;
                }
            }
            if(fullLine){
            for( int x = 0; x < width; x++ ){
                field[x][y] = -1;
            }
        }
        }

    }

    private void gravity() {

    }

    protected boolean isPlaceable(Piece piece, Coordinate c) {

    }

    protected void removePiece(Piece piece) {

    }

    protected void addPiece(Piece piece, Coordinate c) {

    }

    protected int[][] copyField() {

    }

    public void moveRight() {

    }

    public void moveLeft() {

    }

    public void moveDown() {

    }

    public void rotate() {

    }

}
