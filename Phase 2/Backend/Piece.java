package Backend;
public class Piece{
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

public Piece(Piece piece){
    this.shape=piece.shape;
    this.id=piece.id;
    this.name=piece.name;
    this.coordinate=piece.coordinate;


}


public Piece copy(){
    // TODO yada complete this method
    return null;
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