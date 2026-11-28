package Algorithms.BitManipulation;


public class CountSetBits {

    // Method 1: Check every bit
    static int countBits(int n) {

        int count = 0;

        while (n != 0) {

            count += n & 1;
            n >>>= 1;
        }

        return count;
    }

    // Method 2: Brian Kernighan's algorithm
    static int countBitsOptimized(int n) {

        int count = 0;

        while (n != 0) {

            n = n & (n - 1);
            count++;
        }

        return count;
    }

    public static void main(String[] args) {

        int n = 13;

        System.out.println("Count: " + countBits(n));
        System.out.println("Optimized Count: " + countBitsOptimized(n));
    }
}
