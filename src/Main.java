
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

import GUI.UI;
import Solvers.Backtracking;
import Solvers.ISolver;

public class Main {

	static Set<Character> validInput = new HashSet<>();
    


    public static boolean verifyValidInput(String inputStr){
        if(inputStr.length()==0) return false;
		
		for (char character : inputStr.toCharArray()) {
			if(!validInput.contains(character))
				return false;
		}
		return true;
	}
    public static void main(String[] args) {
		String v =  "TWZLIYXUVPNF";

		for (char c : v.toCharArray()) {
			validInput.add(c);
		}
		String solverName;

		int height;
        int width;
		String inputStr;
		while(true) { 
		Scanner scanner= new Scanner(System.in);
		System.out.println("Please introduce an integer to set the height of the field");
	    height=scanner.nextInt();
		System.out.println("Please enter an integer to set the width of the field");
		width=scanner.nextInt();
		System.out.println("Please enter the name of the solver (choose among bad,good and best): ");
		scanner.nextLine();
	    solverName = scanner.nextLine().toUpperCase(); 

	    System.out.println("Enter a set of symbols");
		inputStr=scanner.nextLine().toUpperCase();	
			if(inputStr.length()*5!=height * width){
				System.out.println("Boards Dimensions are not compatible with the pieces");
			}
			else if(!verifyValidInput(inputStr)){
				System.out.println("You have an invalid symbol or duplicates. " +
				"Try using only these letters {'T','W','Z','L','I','Y','X','U','V','P','N','F'}");
			}
			else
				break;
		
			
		}
			
			char[] input = inputStr.toCharArray();
            ISolver solver = new Backtracking(width, height, input);
			long time = System.currentTimeMillis();
			
			if(solver.search(solverName)){
				System.out.println(System.currentTimeMillis()-time);
                UI ui = new UI(width, height, 50);
                ui.setState(solver.getField());
            }
            else 
                System.out.println("No solution");
		} 
       
    }

