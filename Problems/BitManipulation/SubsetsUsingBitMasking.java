package Problems.BitManipulation;
import java.util.*;

public class SubsetsUsingBitMasking {

    static List<List<Integer>> subsets(int[] arr) {

        int n = arr.length;

        List<List<Integer>> result = new ArrayList<>();

        for (int mask = 0; mask < (1 << n); mask++) {

            List<Integer> subset = new ArrayList<>();

            for (int i = 0; i < n; i++) {

                if ((mask & (1 << i)) != 0) {
                    subset.add(arr[i]);
                }
            }

            result.add(subset);
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3};

        List<List<Integer>> result = subsets(arr);

        for (List<Integer> subset : result) {
            System.out.println(subset);
        }
    }
}
