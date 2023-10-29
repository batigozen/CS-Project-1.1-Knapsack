public class Board {
    private int width;
    private int height;
    private int[][] field = new int[width][height]; // Change the size of it
    private Piece currentPiece = new Piece();
    private Piece nextPiece = new Piece();

    // Methods
    public void Board(int width, int height) {

    }

    private void emptyBoard() {

    }

    protected void clearRow() {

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
