package Algorithms.DivideAndConquer;


public class DivideAndConquerBasics {

    static int findMax(int[] arr, int left, int right) {

        // Base case: only one element
        if (left == right) {
            return arr[left];
        }

        // Divide
        int mid = left + (right - left) / 2;

        // Conquer
        int leftMax = findMax(arr, left, mid);
        int rightMax = findMax(arr, mid + 1, right);

        // Combine
        return Math.max(leftMax, rightMax);
    }

    public static void main(String[] args) {

        int[] arr = {10, 45, 20, 80, 35, 60};

        int result = findMax(arr, 0, arr.length - 1);

        System.out.println("Maximum element: " + result);
    }
}
