package Phase3.MyBackend.MySolvers;

import java.util.ArrayList;

public class SumCombinationFinder {

    static int[] vol = {16, 24,27};
    static int targetSum = 1320;
    static ArrayList<Integer> resultCombination = new ArrayList<>();

    public static void main(String[] args) {
        findCombination(0, new ArrayList<>(), 0);

        if (!resultCombination.isEmpty()) {
            System.out.println("Combination: " + resultCombination.size());
        } else {
            System.out.println("No combination found.");
        }
    }

    
    private static void findCombination(int index, ArrayList<Integer> currentCombination, int currentSum) {
        if (currentSum == targetSum) {
            // Combination found
            resultCombination = new ArrayList<>(currentCombination);
            return;
        }

        for (int i = index; i < vol.length; i++) {
            if (currentSum + vol[i] <= targetSum) {
                currentCombination.add(vol[i]);
                findCombination(i, currentCombination, currentSum + vol[i]);
                currentCombination.remove(currentCombination.size() - 1);
            }
        }
    }

}
