/* CHANGES MADE BY BATI:
 * 1) CHANGED THE PENTOMINOS DATABASE
 * 2) CHANGED THE METHODS ACCORDINGLY TO WORK
 */
package Phase3.Data3D;

public class MyData {

    // Standard Placement of Pentominos(No Mutations)
    public static final int[][][][] PENTOMINOS = {
            {
                    // pentomino representation T (X,Y, and Z AXIS)
                    {
                            {
                                    1, 1, 1, 0
                            },
                            {
                                    0, 1, 0, 0
                            },
                            {
                                    0, 1, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            }
                    },
                    {
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            }
                    },
                    {
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            }
                    },
                    {
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            }
                    }
            },
            {
                    // pentomino representation L (X,Y, and Z AXIS)
                    {
                            {
                                    1, 0, 0, 0
                            },
                            {
                                    1, 0, 0, 0
                            },
                            {
                                    1, 0, 0, 0
                            },
                            {
                                    1, 1, 0, 0
                            }
                    },
                    {
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            }
                    },
                    {
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            }
                    },
                    {
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            }
                    }
            },
            {
                    // pentomino representation P (X,Y, and Z AXIS)
                    {
                            {
                                    1, 1, 0, 0
                            },
                            {
                                    1, 1, 0, 0
                            },
                            {
                                    0, 1, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            }
                    },
                    {
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            }
                    },
                    {
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            }
                    },
                    {
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            },
                            {
                                    0, 0, 0, 0
                            }
                    }
            },
    };

    public static final char[] PENTLETTERS = { 'T', 'L', 'P' };

    public static int[][][] getShape(int pentID) {
        int[][][] shape = PENTOMINOS[pentID];
        return shape;
    }

    public static int[][][] getShape(char charactar) {
        for (int i = 0; i < PENTLETTERS.length; i++) {
            if (charactar == PENTLETTERS[i])
                return PENTOMINOS[i];
        }
        return null;
    }

    public static int getID(char character) {
        for (int i = 0; i < PENTLETTERS.length; i++) {
            if (character == PENTLETTERS[i])
                return i;
        }
        return -1;
    }

}