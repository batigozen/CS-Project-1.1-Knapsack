package Solvers.DLX;

import java.util.Arrays;

import GUI.UI;

public class DLXMain {
    
    public static void main(String[] args) {
        char[] input = new char[]{'T','W','Z','L','I','Y','X','U','V','P','N','F'};
        DLXSolver so = new DLXSolver(12, 5, input);
        // System.out.println(Arrays.deepToString(so.matrix));
        // System.out.println(so.matrix.length + " " + so.matrix[0].length);
        so.createDLXStructure();
        if(so.search(null)){
        UI ui = new UI(12,5,50);
        ui.setState(so.getField());
        }
    }
}
