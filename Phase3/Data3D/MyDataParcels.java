package Phase3.Data3D;

public class MyDataParcels {
        
        public static final int[][][][] PARCELS = {
                {
                        //Parcel C = cube
                        {   {0,1,1,1},
                            {0,1,1,1},
                            {0,1,1,1},
                            {0,0,0,0} 
                        },

                        {   {0,1,1,1},
                            {0,1,1,1},
                            {0,1,1,1},
                            {0,0,0,0} 
                        },

                        {   {0,1,1,1},
                            {0,1,1,1},
                            {0,1,1,1},
                            {0,0,0,0} 
                        },

                        {   {0,1,1,1},
                            {0,1,1,1},
                            {0,1,1,1},
                            {0,0,0,0} 
                        }
                },

                {
                        {
                            //Parcel B
                            {0,0,1,1},
                            {0,0,1,1},
                            {0,0,1,1},
                            {0,0,0,0},
                        },
                        {
                            {0,0,1,1},
                            {0,0,1,1},
                            {0,0,1,1},
                            {0,0,0,0},
                        },
                        {
                            {0,0,1,1},
                            {0,0,1,1},
                            {0,0,1,1},
                            {0,0,0,0},
                        },
                        {
                            {0,0,1,1},
                            {0,0,1,1},
                            {0,0,1,1},
                            {0,0,0,0}
                        }
                },


                {
                        {
                            //Parcel A
                            {0,0,1,1},
                            {0,0,1,1},
                            {0,0,0,0},
                            {0,0,0,0},
                        },
                        {                    
                            {0,0,1,1},
                            {0,0,1,1},
                            {0,0,0,0},
                            {0,0,0,0},
                        },
                        {                
                            {0,0,1,1},
                            {0,0,1,1},
                            {0,0,0,0},
                            {0,0,0,0},
                        },
                        {

                            {0,0,1,1},
                            {0,0,1,1},
                            {0,0,0,0},
                            {0,0,0,0}
                        },
                },
        };


        public static final char[] PARCELLETERS = { 'A', 'B', 'C' };

        public static int[][][] getShape(int parcelID) {
            int[][][] shape = PARCELS[parcelID];
            System.out.println(shape);
            return shape;
        }
    
        public static int[][][] getShape(char charactar) {
            for (int i = 0; i < PARCELLETERS.length; i++) {
                if (charactar == PARCELLETERS[i])
                    return PARCELS[i];
            }
            return null;
        }
    
        public static int getID(char character) {
            for (int i = 0; i < PARCELLETERS.length; i++) {
                if (character == PARCELLETERS[i])
                    return i;
            }
            return -1;
        }
}