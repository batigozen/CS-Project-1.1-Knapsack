package Phase3.MyBackend.Pieces;

import Phase3.MyBackend.Pieces.Parceles.AParcel;

public abstract class Piece3D {

protected int[][][] shape;
private int id;
private char name;
private Coordinate3D coordinate;
private int value;
int[][][][] allPossibilities;

public Piece3D(int[][][] shape, int id, char name, Coordinate3D coordinate,int value) {
    this.shape = shape;
    this.id = id;
    this.name = name;
    this.coordinate = coordinate;
    this.value = value;
    allPossibilities = allMutations();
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
    allPossibilities = allMutations();
}

public abstract Piece3D copy();

public abstract int[][][][] allMutations();


public int[][][][] getAllPossibilities() {
    return allPossibilities;
}
public int getValue() {
    return value;
}
public void setValue(int value) {
    this.value = value;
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


public int[][][] rotateX(int[][][] parcelArray) {
    int[][][] rotateArray = new int[parcelArray.length][parcelArray[0][0].length][parcelArray[0].length];
    for (int i = 0; i < rotateArray.length; i++) {
        for (int j = 0; j < rotateArray[0].length; j++) {
            for (int k = 0; k < rotateArray[0][0].length; k++) {
                rotateArray[i][j][k] = parcelArray[i][rotateArray[0][0].length - 1 - k][j];
            }
        }
    }
    return rotateArray;
}



public int[][][] rotateY(int[][][] parcelArray) {
    int[][][] rotateArray = new int[parcelArray[0].length][parcelArray.length][parcelArray[0][0].length];
    for (int i = 0; i < rotateArray.length; i++) {
        for (int j = 0; j < rotateArray[0].length; j++) {
            for (int k = 0; k < rotateArray[0][0].length; k++) {
                rotateArray[i][j][k] = parcelArray[j][rotateArray.length - 1 - i][k];
            }
        }
    }
    return rotateArray;
}



public int[][][] rotateZ(int[][][] parcelArray) {
    int[][][] rotateArray = new int[parcelArray[0][0].length][parcelArray[0].length][parcelArray.length];
    for (int i = 0; i < rotateArray.length; i++) {
        for (int j = 0; j < rotateArray[0].length; j++) {
            for (int k = 0; k < rotateArray[0][0].length; k++) {
                rotateArray[i][j][k] = parcelArray[k][j][rotateArray.length - 1 - i];
            }
        }
    }
    return rotateArray;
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
