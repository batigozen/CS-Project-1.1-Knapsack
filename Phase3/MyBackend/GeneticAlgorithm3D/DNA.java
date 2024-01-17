package Phase3.MyBackend.GeneticAlgorithm3D;

import static Phase3.Data3D.MyData.depth;
import static Phase3.Data3D.MyData.height;
import static Phase3.Data3D.MyData.width;

import java.util.*;

import Phase3.MyBackend.Container;
import Phase3.MyBackend.MySolvers.Greedy;
import Phase3.MyBackend.MySolvers.ISolver;


public class DNA {
  int[] genes;
  Random rand;
  float fitness;
  String type;

  static int count = 0;
  DNA(String type) {
    rand  = new Random();
    this.type = type;
    genes = new int[6];
    if(type.equals("P")){
      for (int i = 0; i < 3; i++) {
        genes[i] = rand.nextInt(100);
      }
    }
    else{
      for (int i = 3; i < genes.length; i++) {
        genes[i] = rand.nextInt(300);
      }
    }
    
    
    
  }

  void calcFitness() {
    ISolver.c.empty();
    Greedy greedyBot = new Greedy(type);
    greedyBot.setParcelAmounts(genes);
    greedyBot.recursiveBacktracking();
    fitness = greedyBot.c.totalValue();

    if(type.equals("P"))
      fitness = map(fitness, 0, 240, 0, 1); 
    
    else
      fitness = map(fitness, 0, 1320, 0, 1);
    
  }

  DNA crossover(DNA partner) {

    DNA child = new DNA(type);

    int Xpoint;
    if(type.equals("P")){
      Xpoint = rand.nextInt(3);
      for (int i = 0; i < 3; i++) {
        if (i > Xpoint) {
          child.genes[i] = genes[i];
        } else {
          child.genes[i] = partner.genes[i];
        }
      }
    }

    else{
      Xpoint = rand.nextInt(7);
      while (Xpoint<3) {
        Xpoint = rand.nextInt(7);
      }
      for (int i = 3; i < genes.length; i++) {
        if (i > Xpoint) {
          child.genes[i] = genes[i];
        } else {
          child.genes[i] = partner.genes[i];
        }
      }
    }
    


    
    return child;
  }



  void mutate(float mutationRate) {
    

    if(type.equals("P")){
      for (int i = 0; i < 3; i++) {
        double random = Math.random();
        if (random < mutationRate)
          genes[i] = rand.nextInt(100);
      }
    }
    else{
      for (int i = 3; i < genes.length; i++) {
        double random = Math.random();
        if (random < mutationRate)
          genes[i] = rand.nextInt(350);
      }
    }
    
  }

  @Override
  public String toString() {
      // TODO Auto-generated method stub
      return Arrays.toString(genes);
  }

  public static float map(float value, float rangeStart, float rangeEnd, float toRangeStart, float toRangeEnd) {

    float valueConv = (toRangeStart) + ((value - rangeStart) * (toRangeStart - toRangeEnd)) / (rangeStart - rangeEnd);

    return valueConv;
  }



  
}
