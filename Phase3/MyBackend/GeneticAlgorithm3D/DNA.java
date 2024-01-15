package Phase3.MyBackend.GeneticAlgorithm3D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import Phase3.MyBackend.Container;
import Phase3.MyBackend.MySolvers.DLXSolver;
import Phase3.MyBackend.MySolvers.MatrixBuilder;


public class DNA {
  List<Integer> genes;
  
  float fitness;
  MatrixBuilder builder;
  String type;

  static int count = 0;
  DNA(String type) {
    this.type = type;
    builder = new MatrixBuilder(new Container(33,8,5), type);
    int size = MatrixBuilder.pentominos.size();
    genes = new ArrayList<>(size);
    for (int i = 0; i < size; i++) {
      genes.add(i);
    }
    
    
    if(count != 0) {
      Collections.shuffle(genes);
    }
    else count++;
    
  }

  void calcFitness() {
    
    int count =0;
    while (fitness<1000 && count<100) {
      DLXSolver solver = new DLXSolver(type, genes);
      solver.solve();
      fitness = solver.getBestValue();
      if(fitness<1000)
        Collections.shuffle(genes);
      count++;
      
    }
    System.out.println(fitness);

    
    
    
    fitness = map(fitness, 0, 1320, 0, 1);
    
  }

  public DNA orderCrossover(DNA parent2) {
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
        offspringGenes.add(i, genes.get(i));
    }

    


    // Step 4: Fill in remaining positions from the other parent
    int index = 0;
    for (int i = 0; i < length; i++) {
        if (index == start) {
            index = end + 1;
        }

        if (!offspringGenes.contains(parent2.genes.get(i))) {
            offspringGenes.add(index , parent2.genes.get(i));
            index++;
        }

    }
    DNA child =new DNA(type);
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
