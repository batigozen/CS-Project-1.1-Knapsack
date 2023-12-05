package Bots.GABot;


public class BotTrainer {
    
    String target;
    int popMax;
    float mutationRate;
    Generation population;
    public BotTrainer(){
        popMax = 1000;
        mutationRate = 0.02f;
        population = new Generation( mutationRate, popMax);

    }

    public void start(){
        // File file = new File("Experiments.csv");
        // PrintWriter out = new PrintWriter(file);
        // int x = 1;
        // for (int i = 0; i < 1000; i += 10) {

        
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
