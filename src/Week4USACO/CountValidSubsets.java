package Week4USACO;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class CountValidSubsets {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] vals = br.readLine().split(" ");
        int numOfElements = Integer.parseInt(vals[0]);
        int subsetLength = Integer.parseInt(vals[1]);
        int requiredSum = Integer.parseInt(vals[2]);

        int index = 0;
        String[] vales = br.readLine().split(" ");
        int[] allNumbers = new int[numOfElements];

        for (int i = 0 ; i < allNumbers.length ; i++) {
            allNumbers[i] = Integer.parseInt(vales[i]);
        }

        ArrayList<Integer> currentNumbers = new ArrayList<>();

        ArrayList<ArrayList<Integer>> allSubsets = new ArrayList<>();

        getSubsets(allNumbers,currentNumbers,index,allSubsets);

        int finalCount = 0;

        for (int i = 0 ; i < allSubsets.size() ; i++) {
            int currentSum = 0;
            for (int j = 0 ; j < allSubsets.get(i).size() ; j++) {
                currentSum += allSubsets.get(i).get(j);

            }
            if (allSubsets.get(i).size() == subsetLength  && currentSum >= requiredSum)
                System.out.println(allSubsets.get(i));
        }

    }


    public static void getSubsets(int[] allNumbers, ArrayList<Integer> currentNumbers, int index, ArrayList<ArrayList<Integer>> allSubsets) {
        if (index == allNumbers.length) {
            allSubsets.add(new ArrayList<>(currentNumbers));
            return;
        }

        currentNumbers.add(allNumbers[index]);
        getSubsets(allNumbers,currentNumbers,index+1,allSubsets);
        currentNumbers.remove(currentNumbers.size() - 1);
        getSubsets(allNumbers, currentNumbers, index+1,allSubsets);



    }

}
