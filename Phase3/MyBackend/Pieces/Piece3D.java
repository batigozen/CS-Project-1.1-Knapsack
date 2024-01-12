package Phase3.MyBackend.Pieces;

public class Piece3D {

private int[][][] shape;
private int id;
private char name;
private Coordinate3D coordinate;
private int value;

public Piece3D(int[][][] shape, int id, char name, Coordinate3D coordinate,int value) {
    this.shape = shape;
    this.id = id;
    this.name = name;
    this.coordinate = coordinate;
    this.value = value;
}

public Piece3D(Piece3D piece) {
    this.shape = new int[piece.shape.length][piece.shape[0].length][piece.shape[0][0].length];
    for (int i = 0; i < piece.shape.length; i++) {
        for (int j = 0; j < piece.shape[0].length; j++) {
            for (int k = 0; k < shape[0][0].length; k++) {
                this.shape[i][j][k] = piece.shape[i][j][k];
            }
            
        }
    }
    this.id = piece.id;
    this.name = piece.name;
    this.coordinate = new Coordinate3D(piece.coordinate.x, piece.coordinate.y,piece.coordinate.z);
}

public Piece3D copy(){
    
    return new Piece3D(this) {
        
    };
}

public int[][][] getShape() {
    return shape;
}

public void setShape(int[][][] shape) {
    this.shape = new int[shape.length][shape[0].length][shape[0][0].length];
    for (int i = 0; i < shape.length; i++) {
        for (int j = 0; j < shape[0].length; j++) {
            for (int k = 0; k < shape[0][0].length; k++) {
                this.shape[i][j][k] = shape[i][j][k];
            }
            
        }
    }
    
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

public Coordinate3D getCoordinate() {
    return coordinate;
}

public void setCoordinate(Coordinate3D coordinate) {
    this.coordinate = new Coordinate3D(coordinate);
}

@Override
public String toString() {
    return name+"";
}

    @Override
    public int hashCode() {
        
        return super.hashCode();
    }


    

                
}
