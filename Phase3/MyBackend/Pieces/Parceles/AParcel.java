package Phase3.MyBackend.Pieces.Parceles;

import Phase3.Data3D.ParcelsData;
import Phase3.MyBackend.Pieces.Coordinate3D;
import Phase3.MyBackend.Pieces.Piece3D;
import Phase3.MyBackend.Pieces.Pentominos.PPent;

public class AParcel extends Piece3D {

    
    public AParcel(){
        super(ParcelsData.ParcelA, 0,'A',new Coordinate3D(),3);
        
    }

    @Override
    public int[][][][] allMutations(){
        // 3 rotations
        int[][][][] parcelA =
            {   {   // int[2][4][2]  
                    {{1,1},{1,1},{1,1},{1,1}},
                    {{1,1},{1,1},{1,1},{1,1}}  
                },
                {   // int[4][2][2]
                    {{1,1},{1,1}},
                    {{1,1},{1,1}},
                    {{1,1},{1,1}},
                    {{1,1},{1,1}}
                },
                {   // int[2][2][4]
                    {{1,1,1,1},{1,1,1,1}},
                    {{1,1,1,1},{1,1,1,1}}    
                }
                
            };

        return parcelA;
    }

    @Override
    public Piece3D copy() {
       Piece3D piece3d = new AParcel();
       piece3d.setCoordinate(new Coordinate3D(getCoordinate()));
        return piece3d;
    };

    
    
}
