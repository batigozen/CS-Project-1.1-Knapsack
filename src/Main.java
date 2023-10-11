
import java.io.File;
import java.util.Scanner;

import GUI.UI;
import Solvers.Backtracking;
import Solvers.ISolver;

public class Main {
    public static char[] convertStringToCharArray(String playerInput){
		if(playerInput!=null && !playerInput.isEmpty()){
			playerInput=playerInput.toUpperCase();
		
		char[] newArray= new char[playerInput.length()];
		for(int i=0;i<playerInput.length();i++){
			newArray[i]=playerInput.charAt(i);
		}
		return newArray;

	}else{
		return new char[0];
	}
	}


    public static boolean verifyValidInput(String inputStr){
        if(inputStr.length()==0) return false;
		String v =  "TWZLIYXUVPNF";
		int nr=0;
		for(int i=0;i<inputStr.length();i++){
			boolean ok=false;
			for(int j=0;j<v.length();j++){
				if(inputStr.charAt(i)==(v.charAt(j))){
					ok=true;
					nr++;
					break;
				}
			}
			if(ok==false){
				return false;
			}
			
		}
	return nr==inputStr.length();
	}
    public static void main(String[] args) {

         Scanner scanner= new Scanner(System.in);
		System.out.println("Please introduce an integer to set the height of the field");
	    int height=scanner.nextInt();
		System.out.println("Please enter an integer to set the width of the field");
	    int width=scanner.nextInt();
	    scanner.nextLine(); 

	    System.out.println("Enter a set of simbols");
		String inputStr=scanner.nextLine();
		if (verifyValidInput(inputStr) && inputStr.length()*5==height * width) { 
			char[] input = convertStringToCharArray(inputStr);
            ISolver solver = new Backtracking(width, height, input);

			if(solver.search()){
                UI ui = new UI(width, height, 50);
                ui.setState(solver.getField());
            }
            else 
                System.out.println("No solution");
		} else {
			System.out.println("You have an invalid symbol or duplicates. " +
				"Try using only these letters {'T','W','Z','L','I','Y','X','U','V','P','N','F'}");
		}
       
    }
}
