package Phase3.MyBackend.Pieces.Pentominos;

import Phase3.Data3D.PentominosData;
import Phase3.MyBackend.Pieces.Coordinate3D;
import Phase3.MyBackend.Pieces.Piece3D;

public class TPent extends Piece3D {

    public TPent() {
        super(PentominosData.shapeT, 6,'T',new Coordinate3D(),5);
        
    }

    public int[][][][] allMutations() {
        int[][][][] allPossibilities = { shape, rotateY(shape),rotateX(shape),
            rotateZ(shape), rotateY(rotateX(shape)),rotateX(rotateX(shape)), rotateZ(rotateX(shape)), rotateX(rotateY(shape)),
            rotateY(rotateY(shape)),
            rotateZ(rotateZ(shape)), rotateX(rotateX(rotateX(shape))), rotateY(rotateZ(shape)),
            rotateY(rotateX(rotateX(shape))),
            rotateZ(rotateX(rotateX(shape))), rotateX(rotateY(rotateX(shape))),
            rotateY(rotateY(rotateX(shape))), rotateZ(rotateZ(rotateX(shape))),
            rotateX(rotateX(rotateY(shape))),
            rotateY(rotateY(rotateY(shape))), rotateZ(rotateZ(rotateZ(shape))),
            rotateY(rotateX(rotateX(rotateX(shape)))),
            rotateX(rotateY(rotateX(rotateX(shape)))),
            rotateX(rotateX(rotateY(rotateX(shape)))),
            rotateY(rotateY(rotateY(rotateX(shape))))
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
