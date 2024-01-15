package Phase3.MyBackend.Pieces.Parceles;

import Phase3.Data3D.ParcelsData;
import Phase3.MyBackend.Pieces.Coordinate3D;
import Phase3.MyBackend.Pieces.Piece3D;
import Phase3.MyBackend.Pieces.Pentominos.PPent;

public class CParcel extends Piece3D {

    int[][][][] allPossibilities; 
    public CParcel() {
        
        super(ParcelsData.parcelC,3,'C',new Coordinate3D(),5);
        allPossibilities = allMutations();
    }

    @Override
    public int[][][][] allMutations(){
        // 1 rotation
        int[][][][] parcelC =
            {
                {   // int[3][3][3]
                    {{1,1,1},{1,1,1},{1,1,1}},
                    {{1,1,1},{1,1,1},{1,1,1}},
                    {{1,1,1},{1,1,1},{1,1,1}}
                }
            };

        return parcelC;
    }

public int[][][][] getAllPossibilities() {
    return allPossibilities;
}


    @Override
    public Piece3D copy() {
       Piece3D piece3d = new CParcel();
       piece3d.setCoordinate(new Coordinate3D(getCoordinate()));
        return piece3d;
    };
    
}
