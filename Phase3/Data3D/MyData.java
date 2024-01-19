/* CHANGES MADE BY BATI:
 * 1) CHANGED THE PENTOMINOS DATABASE
 * 2) CHANGED THE METHODS ACCORDINGLY TO WORK
 */
package Phase3.Data3D;
import java.util.*;
import java.io.File;  // Import the File class

import java.io.FileInputStream;
import java.io.ObjectInputStream;
public class MyData {

        public static final int depth = 33;
        public static final int width = 5;
        public static final int height = 8;
        

        public static List<Integer> indecesPent = read("BestAnswer.bin");

        public static List<Integer> indecesParc = read("ListIntegerObjectPar2.txt");


        private static List<Integer> read(String file){
                
                
                try {
                        FileInputStream fi = new FileInputStream(new File(file));
			ObjectInputStream oi = new ObjectInputStream(fi);


                
                
                List<Integer> indeces =  (List<Integer>) oi.readObject();
                return indeces;

        } catch (Exception e) {
                e.printStackTrace();
        }
        return null;
        }


       
}