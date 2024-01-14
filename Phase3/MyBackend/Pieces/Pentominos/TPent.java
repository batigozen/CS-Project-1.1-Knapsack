package Phase3.MyBackend.Pieces.Pentominos;

import Phase3.Data3D.PentominosData;
import Phase3.MyBackend.Pieces.Coordinate3D;
import Phase3.MyBackend.Pieces.Piece3D;

public class TPent extends Piece3D {

    public TPent() {
        super(PentominosData.shapeT, 5,'T',new Coordinate3D(),5);
        
    }

    public int[][][][] allMutations() {
        int[][][][] allPossibilities = { shape, rotateX(shape), rotateY(shape), rotateZ(shape),
                rotateY(rotateX(shape)), rotateZ(rotateX(shape)), rotateY(rotateZ(shape)), rotateX(rotateX(shape)),
                rotateX(rotateX(rotateX(shape))), rotateY(rotateX(rotateX(shape))),
                rotateZ(rotateX(rotateX(shape))), rotateY(rotateY(rotateY(rotateX(shape))))
        };

        return allPossibilities;
    };


   

    @Override
    public Piece3D copy() {
       Piece3D piece3d = new TPent();
       piece3d.setCoordinate(new Coordinate3D(getCoordinate()));
        return piece3d;
    };
    
}
