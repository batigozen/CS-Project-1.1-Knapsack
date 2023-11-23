package Utilities;

public class Data {
    
    public static final int[][][] PENTOMINOS = {
        {
            // pentomino representation X
                {0,1,0},
                {1,1,1},
                {0,1,0}
        },
        {
            // pentomino representation I
                {1},
                {1},
                {1},
                {1},
                {1}
        },
        {
            // pentomino representation Z
                {1,1,0},
                {0,1,0},
                {0,1,1}
        },
        {
            // pentomino representation T
                {1,1,1},
                {0,1,0},
                {0,1,0}
        },
        {
            // pentomino representation U
                {1,1},
                {1,0},
                {1,1}
        },
        {
            // pentomino representation V
                {1,1,1},
                {1,0,0},
                {1,0,0}
        },
        {
            // pentomino representation W
                {0,0,1},
                {0,1,1},
                {1,1,0}
        },
        {
            // pentomino representation Y
                {1,0},
                {1,1},
                {1,0},
                {1,0}
        },
        {
            // pentomino representation L
                {1,0},
                {1,0},
                {1,0},
                {1,1}
        },
        {
            // pentomino representation P
                {1,1},
                {1,1},
                {0,1}
        },
        {
            // Implement pentomino representation N
                {1,0},
                {1,0},
                {1,1},
                {0,1}
        },
        {
            // Implement pentomino representation F
                {0,1,0}, 
                {1,1,1},
                {1,0,0},
                
        }
    }; 

    public static final char[] PENTLETTERS = {'X','I','Z','T','U','V','W','Y','L','P','N','F'};  
    //  {Z, Y, T, I, P, U, V, N, F, W, L, X};
// {2,7,3,1,9,4,5,10,11,6,8,0}
//P, Y, I, V, N, T, W, F, X, U, Z, L
//{9,7,1,5,10,3,6,11,0,4,2,8}
// {L, P, Z, V, N, T, W, X, F, I, Y, U}
// {8,9,2,5,10,3,6,0,11,1,7,4}
//{P, F, L, X, W, Y, N, V, I, U, Z, T}
//{9,11,8,0,6,7,10,5,1,4,2,3}
//{T, I, N, L, V, W, U, Z, P, F, X, Y}
//{3,1,10,8,5,6,4,2,9,11,0,7}
//{9,4,0,10,11,8,2,5,7,1,3}
//[X, W, L, Y, F, U, V, T, N, P, I, Z]
//{0,6,8,7,11,4,5,3,10,9,1,2}
    public static int[][] getShape(int pentID){
        int[][] shape = PENTOMINOS[pentID];
        return shape;
    }

    public static int[][] getShape(char charactar){
        for (int i = 0; i < PENTLETTERS.length; i++) {
            if(charactar==PENTLETTERS[i])
                return  PENTOMINOS[i];
        }
        return null;
    }

    public static int getID(char charactar){
        for (int i = 0; i < PENTLETTERS.length; i++) {
            if(charactar==PENTLETTERS[i])
                return  i;
        }
        return -1;
    }





}
