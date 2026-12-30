package Week4USACO;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.util.ArrayList;

public class SubsetsWithATargetSum {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] vals = br.readLine().split(" ");
        int N = Integer.parseInt(vals[0]);
        int K = Integer.parseInt(vals[1]);

        int[] allNumbers = new int[N];

        String[] vales = br.readLine().split(" ");
        for (int i = 0 ; i < N ; i++) {
            allNumbers[i] = Integer.parseInt(vales[i]);
        }
        int index = 0;
        ArrayList<Integer> theCurrentNumbers = new ArrayList<>();
        ArrayList<ArrayList<Integer>> allValidSubsets = new ArrayList<>();
        getSubsets(allNumbers,theCurrentNumbers,index,allValidSubsets);

        for (int i = 0 ; i < allValidSubsets.size() ; i++) {
            int size = 0;
            for (int j = 0 ; j < allValidSubsets.get(i).size() ; j++) {
                size += allValidSubsets.get(i).get(j);
            }
            if (size == K) {
                System.out.println(allValidSubsets.get(i));
            }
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
