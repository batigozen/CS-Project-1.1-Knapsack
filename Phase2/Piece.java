public class Piece {
    private int[][] shape;
    private int id;
    private char name;
    private Coordinate coordinate;

    public Piece(int[][] shape, int id, char name, Coordinate coordinate) {
        this.shape = shape;
        this.id = id;
        this.name = name;
        this.coordinate = coordinate;
    }

    public Piece(Piece piece) {
        this.shape = piece.shape;
        this.id = piece.id;
        this.name = piece.name;
        this.coordinate = piece.coordinate;

    }

    public Piece copy() {
        int[][] copyShape = new int[shape.length][shape[0].length];
        for (int i = 0; i < copyShape.length; i++) {
            copyShape[i] = new int[copyShape[i].length];
            for (int j = 0; j < copyShape[i].length; j++) {
                copyShape[i][j] = shape[i][j];
            }
        }
        Coordinate copyCoordinate = new Coordinate(coordinate.x, coordinate.y);
        Piece piece = new Piece(shape, id, name, coordinate);
        return piece;
    }

    public int[][] getShape() {
        return shape;
    }

    public void setShape(int[][] shape) {
        this.shape = shape;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public char getName() {
        return name;
    }

    public void setName(char name) {
        this.name = name;
    }

    public Coordinate getCoordinate() {
        return coordinate;
    }

    public void setCoordinate(Coordinate coordinate) {
        this.coordinate = coordinate;
    }

}