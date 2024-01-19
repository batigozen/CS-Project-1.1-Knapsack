package Phase3.MyBackend.GeneticAlgorithmForDLX;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import Phase3.Data3D.MyData;
import Phase3.MyBackend.Container;
import Phase3.MyBackend.MySolvers.DLXSolver;
import Phase3.MyBackend.MySolvers.MatrixBuilder;


public class Individual {
  List<Integer> genes;
  
  float fitness;
  String type;

  static int counter = 0;
  Individual(String type) {
    this.type = type;

    genes = new ArrayList<>(MyData.indecesPent);

    // int size;
    // if(type.equals("P")) size = MatrixBuilder.parcels.size();
    // else size = MatrixBuilder.pentominos.size();
    
    // for (int i = 0; i < size; i++) {
    //     if(!genes.contains(i))
    //       genes.add(i);
    // }
    
    
    
    if(counter > 50 && counter<70) {
      Collections.shuffle(genes);
    }
    else if(counter>70){
      mutate(0.5f);
      counter++;
    }
    
    else counter++;
    
  }

  void calcFitness() {
    
    
    
      DLXSolver solver = new DLXSolver(type, genes);
      solver.solve();
      fitness = solver.getBestValue();
      
      
    System.out.println(fitness);

    
    
    if(type.equals("P"))
        fitness = map(fitness, 0, 244, 0, 1);
    else
    fitness = map(fitness, 0, 1320, 0, 1);

    
  }

  public Individual orderCrossover(Individual parent2) {
    Random random = new Random();
    int length = genes.size();
    List<Integer> offspringGenes = new ArrayList<>(genes);

    // Step 2: Randomly choose two crossover points
    int point1 = random.nextInt(length);
    int point2 = random.nextInt(length);
    int start = Math.min(point1, point2);
    int end = Math.max(point1, point2);

    // Step 3: Copy genetic material between crossover points
    for (int i = start; i <= end; i++) {
        offspringGenes.set(i, genes.get(i));
    }

    


    // Step 4: Fill in remaining positions from the other parent
    int index = 0;
    for (int i = 0; i < length; i++) {
        if (index == start) {
            index = end + 1;
        }

        if (!offspringGenes.contains(parent2.genes.get(i))) {
            offspringGenes.set(index , parent2.genes.get(i));
            index++;
        }

    }
    Individual child =new Individual(type);
    child.setGenes(offspringGenes);
    return child;
}



  void mutate(float mutationRate) {
    
    for (int i = 0; i < genes.size(); i++) {
      Random rand = new Random();
      double random = rand.nextDouble();
      if (random < mutationRate) {
        
        int index = getIndex(i);
        Collections.swap(genes,i,index);
      }
    }
  }

  int getIndex(int i){
    Random random = new Random();
    int index = random.nextInt(genes.size());
    while (index==i) {
      index = random.nextInt(genes.size());
    }
    return index;
  }
 
  public void setGenes(List<Integer> genes) {

    this.genes.clear();
    for (Integer bs : genes) {
        this.genes.add(bs);
    }
      
  }

  public static float map(float value, float rangeStart, float rangeEnd, float toRangeStart, float toRangeEnd) {

    float valueConv = (toRangeStart) + ((value - rangeStart) * (toRangeStart - toRangeEnd)) / (rangeStart - rangeEnd);

    return valueConv;
  }



  
}
