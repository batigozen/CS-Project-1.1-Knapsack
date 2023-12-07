package Bots.GABot;


public class BotTrainer {
    
    String target;
    int popMax;
    float mutationRate;
    Generation population;
    public BotTrainer(){
        popMax = 100;
        mutationRate = 0.002f;
        population = new Generation( mutationRate, popMax);

    }

    public double[] start(){
       

        
        while (!population.finished()&&population.generations<50) {
            population.naturalSelection();
            population.generate();
            population.calcFitness();
            System.out.println(population.getBest());
            printProgress(population.generations*2);
        }

        System.out.println(population.getGenerations());
        System.out.println(population.getBest());
     
        return population.getBestDouble();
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
