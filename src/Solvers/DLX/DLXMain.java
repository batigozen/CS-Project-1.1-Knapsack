package Solvers.DLX;

import java.util.Arrays;

import GUI.UI;

public class DLXMain {
    
    public static void main(String[] args) {
        char[] input = new char[]{'Y','N','F','X','U','V','P','T','W','Z','L','I'};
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
