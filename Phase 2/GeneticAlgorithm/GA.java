package GeneticAlgorithm;

import java.io.File;
import java.io.PrintWriter;


public class GA {

    String target;
    int popMax;
    float mutationRate;
    population population;
    public GA(){
    }

    public void start() throws Exception {
        // File file = new File("Experiments.csv");
        // PrintWriter out = new PrintWriter(file);
        // int x = 1;
        // for (int i = 0; i < 1000; i += 10) {

        target = "HELLO WORLD";
        // if (i > 100) {
        // x++;
        // }
        popMax = 500;
        mutationRate = 0.3f;
        population = new population( mutationRate, popMax);

        long time = System.currentTimeMillis();
        while (!population.finished()) {
            System.out.println("natural; selection");
            population.naturalSelection();
            System.out.println("Generate");
            population.generate();
            System.out.println("fitness");
            population.calcFitness();
            // population.allPhrases();

            System.out.println(population.getBest());

        }

        System.out.println(population.getGenerations());
        System.out.println(population.getBest());
        long time1 = System.currentTimeMillis() - time;

        System.out.println(time1 + "," + popMax + "," + mutationRate + "," + population.getGenerations());

        // }
        // out.close();
    }

    
}
