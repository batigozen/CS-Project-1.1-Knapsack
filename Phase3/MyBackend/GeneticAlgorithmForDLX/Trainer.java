package Phase3.MyBackend.GeneticAlgorithmForDLX;

import java.util.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
public class Trainer {
    int popMax;
    float mutationRate;
    Population population;
    String type;

    public Trainer(String type){
        this.type = type;
        counter++;
    }

    public List<Integer> start(){

        popMax = 100;
        mutationRate = 0.2f;
        population = new Population(mutationRate, popMax, type);
        long time = System.currentTimeMillis();
        while (!population.finished()) {
            population.naturalSelection();
            population.generate();
            population.calcFitness();
            // System.out.println(population.getBestArray().toString());
            // printProgress(population.generations,time);
            if(System.currentTimeMillis() - time >50 *60 * 1000) break;
            System.out.println(population.getBest().fitness);
        }

        System.out.println(population.getGenerations());
        System.out.println(population.getBest());
        try{
            BufferedWriter writer = new BufferedWriter(new FileWriter("BestAnswerTextPent.txt"));
            FileOutputStream f = new FileOutputStream(new File("ListIntegerObjectPent"+counter+".txt"));
			ObjectOutputStream o = new ObjectOutputStream(f);
                writer.write(population.getBestArray().toString());
                o.writeObject(population.getBestArray());
            
            System.out.println("Data has been written to the file successfully.");
        } catch (IOException e) {
            System.err.println("Error writing to the file: " + e.getMessage());
        }
        long time1 = System.currentTimeMillis() - time;

        System.out.println(time1 + "," + popMax + "," + mutationRate + "," + population.getGenerations());

        return population.getBestArray();
    }

    
    private void printProgress(int progress, long time) {
        System.out.print("\033[H\033[2J");  
        System.out.flush();  
        System.out.print("\u001B[34m");
        System.out.println("Finding best sequence in progress "+progress+"%");
        int range =(int) Population.map( System.currentTimeMillis() -time, 0, 2 * 60 * 1000, 0, 100);
        for(int i = 0; i < range; i++){
            // Something that allows user input/interaction capable to stop the progressbar
            System.out.print("█");
            
        }
        System.out.println("\u001B[0m");
    }

    static int counter = 0;
    public static void main(String[] args) {
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                Trainer g = new Trainer("Pe");
        
                g.start();
            }
        };
            
        for (int i = 0; i < 3; i++) {
            Thread t1 = new Thread(runnable);
            t1.start();
        }
       
        
        
    }
}
