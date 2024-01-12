package Phase3.MyBackend.Pieces.Pentominos;

import Phase3.MyBackend.Pieces.Coordinate3D;
import Phase3.MyBackend.Pieces.Piece3D;

public class LPent extends Piece3D {

    public LPent(int[][][] shape, int id, char name, Coordinate3D coordinate, int value) {
        super(shape, id, name, coordinate, value);
        //TODO Auto-generated constructor stub
    }

    public LPent() {
        // TODO add the right data here and dont forget to set the shape right
        super(new int[5][5][5], 2,'P',new Coordinate3D(),3);
    }

    
    
}
