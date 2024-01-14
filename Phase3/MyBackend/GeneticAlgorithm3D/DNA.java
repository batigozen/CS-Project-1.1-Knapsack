package Phase3.MyBackend.GeneticAlgorithm3D;


import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import Phase3.MyBackend.Container;
import Phase3.MyBackend.MySolvers.DLXSolver;
import Phase3.MyBackend.Pieces.Piece3D;
import Phase3.MyBackend.Pieces.Parceles.AParcel;
import Phase3.MyBackend.Pieces.Parceles.BParcel;
import Phase3.MyBackend.Pieces.Parceles.CParcel;
import Phase3.MyBackend.Pieces.Pentominos.LPent;
import Phase3.MyBackend.Pieces.Pentominos.PPent;
import Phase3.MyBackend.Pieces.Pentominos.TPent;

public class DNA {
  float fitness;
  String type;
  List<Piece3D> genes;
  Container cube;
  int numberpieces;
  int volume;
  Random rand;
  int width , height, depth;
  public DNA(int depth, int height,int width,String type){
    rand = new Random();
    this.cube=new Container(depth,height,width);
    this.type = type;

    this.depth = depth;
    this.height = height;
    this.width = width;


    this.genes = new ArrayList<>();
    volume = width*height*depth;

    if(type.equalsIgnoreCase("P")||type.equalsIgnoreCase("Parcel")){
        initParcels();
    }
    else{

        initPentominos();
    }

  }


  public int getNumberOfPentominos(){
    return numberpieces;

  }

  private void initParcels(){
        int aSpace = 16;
        int bSpace = 24;
        int cSpace = 27;
        
        int numParA = rand.nextInt(volume/aSpace);


        int emptySpacesAfterA = volume;
        if(numParA != 0)
            emptySpacesAfterA = volume/numParA;

        
        int numParB = rand.nextInt(emptySpacesAfterA/bSpace);

        int emptySpacesAfterB = emptySpacesAfterA;
        if(numParB!=0)
            emptySpacesAfterB = volume/numParB;

        
        int numParC = rand.nextInt(emptySpacesAfterB/cSpace);


        for (int i = 0; i < numParA; i++) {
            genes.add(new AParcel());
        }
        for (int i = 0; i < numParB; i++) {
            genes.add(new BParcel());
        }
        for (int i = 0; i < numParC; i++) {
            genes.add(new CParcel());
        }
  }

  private void initPentominos(){

        int lSpace = 1;
        int pSpace = 1;
        int tSpace = 1;
        // 3 4 5         l p t
        
        int numParA = rand.nextInt(volume/lSpace);
        int emptySpacesAfterA = volume;
        if(numParA != 0)
            emptySpacesAfterA = volume/numParA;
        
        int numParB = rand.nextInt(emptySpacesAfterA/pSpace);
        int emptySpacesAfterB = emptySpacesAfterA;
        if(numParB != 0)
            emptySpacesAfterB = volume/numParB;


        int numParC = rand.nextInt(emptySpacesAfterB/tSpace);


        for (int i = 0; i < numParA; i++) {
            genes.add(new LPent());
        }
        for (int i = 0; i < numParB; i++) {
            genes.add(new PPent());
        }
        for (int i = 0; i < numParC; i++) {
            genes.add(new TPent());
        }
  }



  



protected void calcFitness() {
    DLXSolver solver = new DLXSolver(width,height,depth, genes);
    solver.solve();
    int[][][] container = solver.getSolution();
    for (int i = 0; i < container.length; i++) {
        for (int j = 0; j < container[0].length; j++) {
            for (int k = 0; k < container[0][0].length; k++) {
                if(container[i][j][k] != 0)
                    fitness++;
            }
        }
    }

   System.out.println(fitness);
   fitness =  map(fitness, 0, volume, 0, 1);

}









//TO DO
//-cut the sequence randomly and combine the 2 sequence
DNA crossover(DNA partner) {
    Random random = new Random();
    DNA child = new DNA(depth,height,width,type);
   

    int Xpoint;
    if(genes.size() > partner.genes.size())
        Xpoint = (int) (random.nextInt(genes.size()));
    else
        Xpoint = (int) (random.nextInt(partner.genes.size()));

    for (int i = 0; i < genes.size(); i++) {
      if (i > Xpoint) {
        child.genes.add(i, genes.get(i).copy());
      } 
      else {
        if(partner.genes.get(i) != null)
            child.genes.add(i, partner.genes.get(i).copy());
        else {
            
            Piece3D parcel;
            
            int check = rand.nextInt(100);
            if(type.equalsIgnoreCase("P")||type.equalsIgnoreCase("Parcel")){
                if(check <= 34)
                    parcel = new AParcel();
                else if(check <=67)
                    parcel = new BParcel();
                else 
                    parcel = new CParcel();
            }
            else{
                if(check <= 34)
                    parcel = new LPent();
                else if(check <=67)
                    parcel = new TPent();
                else 
                    parcel = new PPent();
            }
            child.genes.add(parcel);
            
            }
        
        }
           
      
    }
    return child;
}

//Changing xYZ for some pieces
//take random pieces and change the coordinates 

void mutate(float mutationRate) {
    
    for (int i = 0; i < genes.size(); i++) {
        float check1 = rand.nextFloat();
        if(check1<mutationRate){
            genes.remove(i);
            Piece3D parcel;
            int check = rand.nextInt(100);
            if(type.equalsIgnoreCase("P")||type.equalsIgnoreCase("Parcel")){
            if(check <= 34)
                parcel = new AParcel();
            else if(check <=67)
                parcel = new BParcel();
            else 
                parcel = new CParcel();
            }
            else{
                if(check <= 34)
                    parcel = new LPent();
                else if(check <=67)
                    parcel = new TPent();
                else 
                    parcel = new PPent();
            }
            genes.add(i, parcel);
        }
        
    }
}
 

public static float map(float value, float rangeStart, float rangeEnd, float toRangeStart, float toRangeEnd) {

    float valueConv = (toRangeStart) + ((value - rangeStart) * (toRangeStart - toRangeEnd)) / (rangeStart - rangeEnd);

    return valueConv;
  }
    
}
