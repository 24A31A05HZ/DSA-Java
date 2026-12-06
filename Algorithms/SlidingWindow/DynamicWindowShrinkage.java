package Algorithms.SlidingWindow;


public class DynamicWindowShrinkage {

    // Assumes positive array elements
    public static int minimumWindowLength(
        int[] arr, int target
    ) {

        int left = 0;
        int windowSum = 0;
        int minLength = Integer.MAX_VALUE;

        for (int right = 0; right < arr.length; right++) {

            windowSum += arr[right];

            // Shrink while the condition is satisfied
            while (windowSum >= target) {

                int currentLength = right - left + 1;

                minLength = Math.min(
                    minLength, currentLength
                );

                // Remove leftmost element
                windowSum -= arr[left];
                left++;
            }
        }

        return minLength == Integer.MAX_VALUE
            ? 0 : minLength;
    }

    public static void main(String[] args) {

        int[] arr = {2, 3, 1, 2, 4, 3};
        int target = 7;

        System.out.println(
            "Minimum Window Length: " +
            minimumWindowLength(arr, target)
        );
    }
}
