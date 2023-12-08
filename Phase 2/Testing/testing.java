package Testing;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import Backend.Game;
import GeneticAlgorithm.GA;

import Bots.GABot.BotTrainer;

public class testing {
    

public static void main(String[] args) {
    
   

    try (BufferedWriter writer = new BufferedWriter(new FileWriter("AdvancedBotExperiment.csv", true))) {
        
        for (int i = 0; i <1000 ; i++) {
            
            Game gameAdvanced = new Game("a", 15, 5);
            double[] vector = {-0.01780226807138896,0.015979968740646666,-0.018496172434321223,-0.0031385116984760097};
            gameAdvanced.setVector(vector);
            while (!gameAdvanced.runFitnessBot()) {
                
            } 
            Game gameBasic = new Game("b", 15, 5);
            while (!gameBasic.runFitnessBot()) {
                
            } 

            Game gameDummy = new Game("d", 15, 5);
            while (!gameDummy.runFitnessBot()) {
                
            } 

            writer.append(gameAdvanced.getScore()+","+gameBasic.getScore()+","+gameDummy.getScore()+"\n");
            printProgress(i/10);
        }
        
        
       
    } catch (IOException e) {
        e.printStackTrace();
    }
    
    
}

private static void printProgress(int progress) {
    System.out.print("\033[H\033[2J");  
    System.out.flush();  
    System.out.print("\u001B[31m");
    System.out.println("Training bot in progress "+progress+"%");
    for(int i = 0; i < progress; i++){
        System.out.print("█");
        
    }
    System.out.println("\u001B[0m");
}

}
