package Phase3.MyBackend.GeneticAlgorithm3D;

import java.util.*;

import Phase3.MyBackend.Pieces.Piece3D;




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

    public List<Piece3D> start(){

        popMax = 200;
        mutationRate = 0.02f;
        population = new Population(width, height, depth, mutationRate, popMax, type);
        long time = System.currentTimeMillis();
        while (!population.finished()) {
            population.naturalSelection();
            population.generate();
            population.calcFitness();
            System.out.println(population.getBest());
            printProgress(population.generations);
        }

        System.out.println(population.getGenerations());
        System.out.println(population.getBest());
        long time1 = System.currentTimeMillis() - time;

        System.out.println(time1 + "," + popMax + "," + mutationRate + "," + population.getGenerations());

        return population.getBestArray();
    }

    
    private void printProgress(int progress) {
        System.out.print("\033[H\033[2J");  
        System.out.flush();  
        System.out.print("\u001B[34m");
        System.out.println("Finding best sequence in progress "+progress+"%");
        for(int i = 0; i < progress; i++){
            // Something that allows user input/interaction capable to stop the progressbar
            System.out.print("█");
            
        }
        System.out.println("\u001B[0m");
    }


    public static void main(String[] args) {
        GA g = new GA(5, 8, 33, "Pent");
        g.start();
    }
}

