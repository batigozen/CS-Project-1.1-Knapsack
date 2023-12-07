package Testing;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import GeneticAlgorithm.GA;
import java.util.*;

public class testing {
    

public static void main(String[] args) {
    
   

    Set<String> seq = new HashSet<>();
    try (BufferedWriter writer = new BufferedWriter(new FileWriter("BasicBot1.csv", true))) {
        for (int i = 0; i < 50; i++) {
           
            GA ga = new GA("b");
            Character[] chars = ga.start();
            String line = "";
            
            for (int j = 0; j < chars.length; j++) {
                if(j==chars.length-1)
                    line+= chars[j]+"\n";
                else
                    line+= chars[j]+",";
            }
            if(!seq.contains(line)){
                seq.add(line);
                writer.append(line);
            }
        }
        
       
    } catch (IOException e) {
        e.printStackTrace();
    }
    
    
}


}
