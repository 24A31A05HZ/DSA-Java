package Algorithms.Searching;


public class LowerBound {

    public static int find(int[] arr, int target) {

        int left = 0;
        int right = arr.length;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (arr[mid] >= target) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 20, 20, 30, 40};

        System.out.println(find(arr, 20));
        System.out.println(find(arr, 25));
    }
}
