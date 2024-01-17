package Phase3.MyBackend.GeneticAlgorithm3D;

import java.util.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;




public class GA {

    int popMax;
    float mutationRate;
    Population population;
    String type;
    int width, height, depth;

    public GA(int width,int height,int depth,String type){
        this.type = type;
        this.depth = depth;
        this.height = height;
        this.width = width;
    }

    public int[] start(){

        popMax = 100;
        mutationRate = 0.02f;
        population = new Population(mutationRate, popMax, type);
        long time = System.currentTimeMillis();
        while (!population.finished()) {
            population.naturalSelection();
            population.generate();
            population.calcFitness();
            System.out.println(Arrays.toString(population.getBestArray()));
            // printProgress(population.generations,time);
            if(System.currentTimeMillis() - time > 5*60 * 1000) break;
            System.out.println(population.getBest());
        }

        System.out.println(population.getGenerations());
        System.out.println(population.getBest());
        // try (BufferedWriter writer = new BufferedWriter(new FileWriter("BestAnswer1.txt"))) {
        //     for (Integer bs : population.getBestArray()) {
                
        //             writer.write(bs+",");
                
        //         writer.write("\n");
        //     }
            
        //     System.out.println("Data has been written to the file successfully.");
        // } catch (IOException e) {
        //     System.err.println("Error writing to the file: " + e.getMessage());
        // }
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


    public static void main(String[] args) {
        GA g = new GA(5, 8, 33, "P");
        g.start();
    }
}

