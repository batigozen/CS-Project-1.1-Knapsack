import java.util.Random;

public class Bot {
    private Board board;
    private Random random;

    public TetrisBot(int width, int height) {
        board = new Board(width, height);
        random = new Random();
    }

    public void play() {
        while (!isGameOver()) {
            
            int pieceID = random.nextInt(Piece.NUM_PIECES);
            Piece piece = new Piece(pieceID);

            
            Move bestMove = findBestMove(piece);

            
            if (bestMove != null) {
                executeMove(piece, bestMove);
            }
        }
    }

    private boolean isGameOver() {
        return false; 
    }

    private Move findBestMove(Piece piece) {
        
        int randomMove = random.nextInt(3);
        switch (randomMove) {
            case 0:
                return Move.LEFT;
            case 1:
                return Move.RIGHT;
            case 2:
                return Move.ROTATE;
            default:
                return null;
        }
    }

    private void executeMove(Piece piece, Move move) {
        switch (move) {
            case LEFT:
                board.moveLeft();
                break;
            case RIGHT:
                board.moveRight();
                break;
            case ROTATE:
                board.rotate();
                break;
            
        }
    }

    public static void main(String[] args) {
        TetrisBot bot = new TetrisBot(10, 20); 
        bot.play();
    }
}

enum Move {
    LEFT,
    RIGHT,
    ROTATE
}