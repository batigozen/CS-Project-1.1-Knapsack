package GeneticAlgorithm;



public class GA {

    String target;
    int popMax;
    float mutationRate;
    Population population;
    String bot;
    public GA(String bot){
        this.bot = bot;
    }

    public Character[] start(){
        // File file = new File("Experiments.csv");
        // PrintWriter out = new PrintWriter(file);
        // int x = 1;
        // for (int i = 0; i < 1000; i += 10) {

        target = "HELLO WORLD";
        // if (i > 100) {
        // x++;
        // }
        popMax = 100;
        mutationRate = 0.02f;
        population = new Population( mutationRate, popMax, bot);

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

        // }
        // out.close();
        return population.getBestArray();
    }

    
    private static void printProgress(int progress) {
        // System.out.print("\033[H\033[2J");  
        // System.out.flush();  
        System.out.print("\u001B[34m");
        System.out.println("Finding best sequence in progress "+progress+"%");
        for(int i = 0; i < progress; i++){
            // Something that allows user input/interaction capable to stop the progressbar
            System.out.print("█");
            
        }
        System.out.println("\u001B[0m");
    }
}
