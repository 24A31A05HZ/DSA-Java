package Algorithms.SlidingWindow;


public class DynamicWindowExpansion {

    // Finds the first window whose sum >= target
    // Assumes positive array elements
    public static int[] findFirstWindow(int[] arr, int target) {

        int left = 0;
        int windowSum = 0;

        for (int right = 0; right < arr.length; right++) {

            // Expand window
            windowSum += arr[right];

            // Check current window
            if (windowSum >= target) {

                return new int[] {left, right};
            }
        }

        return new int[] {-1, -1};
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int target = 6;

        int[] result = findFirstWindow(arr, target);

        if (result[0] != -1) {

            System.out.println(
                "Window: [" + result[0] +
                ", " + result[1] + "]"
            );

        } else {

            System.out.println("No valid window found");
        }
    }
}
