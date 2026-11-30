package Problems.BitManipulation;


public class SingleNumber {

    static int singleNumber(int[] arr) {

        int result = 0;

        for (int num : arr) {
            result ^= num;
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {4, 1, 2, 1, 2};

        System.out.println(singleNumber(arr));
    }
}
