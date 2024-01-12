package Phase3.MyBackend.Pieces.Parceles;

import Phase3.MyBackend.Pieces.Coordinate3D;
import Phase3.MyBackend.Pieces.Piece3D;

public class AParcel extends Piece3D {

    public AParcel(int[][][] shape, int id, char name, Coordinate3D coordinate, int value) {
        super(shape, id, name, coordinate, value);
        
    }
    public AParcel(){
        super(new Piece3D(null){});
    }
    
}
