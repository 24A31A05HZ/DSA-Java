package Problems.BitManipulation;


public class MissingNumber {

    static int missingNumber(int[] arr) {

        int result = arr.length;

        for (int i = 0; i < arr.length; i++) {

            result ^= i;
            result ^= arr[i];
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {3, 0, 1};

        System.out.println(missingNumber(arr));
    }
}
