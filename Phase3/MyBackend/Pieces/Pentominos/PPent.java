package Phase3.MyBackend.Pieces.Pentominos;

import Phase3.Data3D.PentominosData;
import Phase3.MyBackend.Pieces.Coordinate3D;
import Phase3.MyBackend.Pieces.Piece3D;

public class PPent extends Piece3D {

    public PPent() {
        super(PentominosData.shapeP, 4,'P',new Coordinate3D(),4);
    }


    @Override
    public int[][][][] allMutations() {
        int[][][][] allPossibilities = { shape, rotateX(shape), rotateY(shape),
                rotateZ(shape), rotateX(rotateX(shape)),
                rotateY(rotateX(shape)), rotateZ(rotateX(shape)), rotateX(rotateY(shape)),
                rotateY(rotateY(shape)),
                rotateY(rotateZ(shape)), rotateZ(rotateZ(shape)),
                rotateX(rotateX(rotateX(shape))),
                rotateY(rotateX(rotateX(shape))), rotateZ(rotateX(rotateX(shape))),
                rotateX(rotateY(rotateX(shape))),
                rotateY(rotateY(rotateX(shape))), rotateZ(rotateZ(rotateX(shape))),
                rotateX(rotateX(rotateY(shape))),
                rotateY(rotateY(rotateY(shape))), rotateZ(rotateZ(rotateZ(shape))),
                rotateY(rotateX(rotateX(rotateX(shape)))),
                rotateX(rotateY(rotateX(rotateX(shape)))),
                rotateX(rotateX(rotateY(rotateX(shape)))),
                rotateY(rotateY(rotateY(rotateX(shape))))
        };

        return allPossibilities;
    }


    @Override
    public Piece3D copy() {
       Piece3D piece3d = new PPent();
       piece3d.setCoordinate(new Coordinate3D(getCoordinate()));
        return piece3d;
    };
    
}
