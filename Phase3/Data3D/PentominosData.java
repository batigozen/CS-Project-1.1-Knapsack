package Phase3.Data3D;


public class PentominosData {
    

    // representations of parcels
    public static int[][][] shapeL = { { { 1 }, { 1 }, { 1 }, { 1 } }, { { 1 }, { 0 }, { 0 }, { 0 } } };
    public static int[][][] shapeP = { { { 1, 1 }, { 1, 1 }, { 1, 0 } } };
    public static int[][][] shapeT = { { { 1, 1, 1 }, { 0, 1, 0 }, { 0, 1, 0 } } };
 
    /**
     * Method used to rotate a PentominoParcel around the X axis.
     */
    public static int[][][] rotateX(int[][][] parcelArray) {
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

    /**
     * Method used to rotate a PentominoParcel around the Y axis.
     */
    public static int[][][] rotateY(int[][][] parcelArray) {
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

    /**
     * Method used to rotate a PentominoParcel around the Z axis.
     */
    public static int[][][] rotateZ(int[][][] parcelArray) {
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

    // all possible rotations parcel L
    public static int[][][][] parcelLRot() {
        int[][][][] allPossibilities = {
                shapeL, rotateY(shapeL),rotateX(shapeL),
                rotateZ(shapeL), rotateY(rotateX(shapeL)),rotateX(rotateX(shapeL)), rotateZ(rotateX(shapeL)), rotateX(rotateY(shapeL)),
                rotateY(rotateY(shapeL)),
                rotateZ(rotateZ(shapeL)), rotateX(rotateX(rotateX(shapeL))), rotateY(rotateZ(shapeL)),
                rotateY(rotateX(rotateX(shapeL))),
                rotateZ(rotateX(rotateX(shapeL))), rotateX(rotateY(rotateX(shapeL))),
                rotateY(rotateY(rotateX(shapeL))), rotateZ(rotateZ(rotateX(shapeL))),
                rotateX(rotateX(rotateY(shapeL))),
                rotateY(rotateY(rotateY(shapeL))), rotateZ(rotateZ(rotateZ(shapeL))),
                rotateY(rotateX(rotateX(rotateX(shapeL)))),
                rotateX(rotateY(rotateX(rotateX(shapeL)))),
                rotateX(rotateX(rotateY(rotateX(shapeL)))),
                rotateY(rotateY(rotateY(rotateX(shapeL))))
        };
     return allPossibilities;
    };

    
    // all possible rotations parcel P
    public static int[][][][] parcelPRot() {
        int[][][][] allPossibilities = { shapeP, rotateX(shapeP), rotateY(shapeP),
                rotateZ(shapeP), rotateX(rotateX(shapeP)),
                rotateY(rotateX(shapeP)), rotateZ(rotateX(shapeP)), rotateX(rotateY(shapeP)),
                rotateY(rotateY(shapeP)),
                rotateY(rotateZ(shapeP)), rotateZ(rotateZ(shapeP)),
                rotateX(rotateX(rotateX(shapeP))),
                rotateY(rotateX(rotateX(shapeP))), rotateZ(rotateX(rotateX(shapeP))),
                rotateX(rotateY(rotateX(shapeP))),
                rotateY(rotateY(rotateX(shapeP))), rotateZ(rotateZ(rotateX(shapeP))),
                rotateX(rotateX(rotateY(shapeP))),
                rotateY(rotateY(rotateY(shapeP))), rotateZ(rotateZ(rotateZ(shapeP))),
                rotateY(rotateX(rotateX(rotateX(shapeP)))),
                rotateX(rotateY(rotateX(rotateX(shapeP)))),
                rotateX(rotateX(rotateY(rotateX(shapeP)))),
                rotateY(rotateY(rotateY(rotateX(shapeP))))
        };

        return allPossibilities;
    };

    // all possible rotations parcel T
    public static int[][][][] parcelTRot() {
        int[][][][] allPossibilities = { shapeT, rotateX(shapeT), rotateY(shapeT), rotateZ(shapeT),
                rotateY(rotateX(shapeT)), rotateZ(rotateX(shapeT)), rotateY(rotateZ(shapeT)), rotateX(rotateX(shapeT)),
                rotateX(rotateX(rotateX(shapeT))), rotateY(rotateX(rotateX(shapeT))),
                rotateZ(rotateX(rotateX(shapeT))), rotateY(rotateY(rotateY(rotateX(shapeT))))
        };

        return allPossibilities;
    };

  

   
}