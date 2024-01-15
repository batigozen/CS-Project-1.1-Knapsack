package Phase3.MyBackend.GeneticAlgorithm3D;
import java.util.*;


public class Population {

  float mutationRate;
  DNA[] population;
  ArrayList<DNA> matingPool;
  int generations;
  boolean finished;
  int perfectScore;
  String tybe;

  Population(float m, int num,String tybe) {
    mutationRate = m;
    population = new DNA[num];
    this.tybe = tybe;
    for (int i = 0; i < population.length; i++) {
      population[i] = new DNA(tybe);
    }
    calcFitness();
    matingPool = new ArrayList<DNA>();
    finished = false;
    generations = 0;

    perfectScore = 1;
  }

  
  void calcFitness() {
    List<Thread> threads = new ArrayList<>();

    
    for (int i = 0; i < population.length; i++) {
      // population[i].calcFitness();
      
          FitnessCalculator calculator = new FitnessCalculator(population[i]);
          Thread thread = new Thread(calculator);
          thread.start();
          threads.add(thread);
          try {
            thread.join();
          } catch (InterruptedException e) {
            e.printStackTrace();
          }
          
    }

    

  }

  void naturalSelection() {
    // Clear the ArrayList
    matingPool.clear();

    float maxFitness = 0;
    for (int i = 0; i < population.length; i++) {
      if (population[i].fitness > maxFitness) {
        maxFitness = population[i].fitness;
      }
    }

    for (int i = 0; i < population.length; i++) {

      float fitness = map(population[i].fitness, 0, maxFitness, 0, 1);
      int n = (int) fitness*100; // Arbitrary multiplier, we can also use monte carlo method
      if (population[i].fitness == maxFitness) {
        for (int j = 0; j < n; j++) { // and pick two random numbers
          matingPool.add(population[i]);
        }
      }
      System.out.println(maxFitness);
    }
  }

  public static float map(float value, float rangeStart, float rangeEnd, float toRangeStart, float toRangeEnd) {

    float valueConv = (toRangeStart) + ((value - rangeStart) * (toRangeStart - toRangeEnd)) / (rangeStart - rangeEnd);

    return valueConv;
  }

  void generate() {
    // Refill the population with children from the mating pool
    for (int i = 0; i < population.length; i++) {
      int a = (int) (Math.random() * matingPool.size());
      int b = (int) (Math.random() * matingPool.size());
      DNA partnerA = matingPool.get(a);
      DNA partnerB = matingPool.get(b);
      DNA child = partnerA.orderCrossover(partnerB);
      child.mutate(mutationRate);
      population[i] = child;
    }
    generations++;
  }

  DNA getBest() {
    float worldrecord = 0.0f;
    int index = 0;
    for (int i = 0; i < population.length; i++) {
      if (population[i].fitness > worldrecord) {
        index = i;
        worldrecord = population[i].fitness;
      }
    }

    if (worldrecord >= perfectScore)
      finished = true;
    return population[index];
  }

  List<Integer> getBestArray() {
    float worldrecord = 0.0f;
    int index = 0;
    for (int i = 0; i < population.length; i++) {
      if (population[i].fitness > worldrecord) {
        index = i;
        worldrecord = population[i].fitness;
      }
    }

    if (worldrecord >= perfectScore)
      finished = true;
    return population[index].genes;
  }

  boolean finished() {
    return finished;
  }

  int getGenerations() {
    return generations;
  }

  float getAverageFitness() {
    float total = 0;
    for (int i = 0; i < population.length; i++) {
      total += population[i].fitness;
    }
    return total / (population.length);
  }


  /**
   * InnerPopulation
   */
  public class FitnessCalculator implements Runnable{
    DNA dnas;
    FitnessCalculator(DNA dnas){
      this.dnas = dnas;
    }
    @Override
    public void run() {
      dnas.calcFitness();
    }


    
  }
}
