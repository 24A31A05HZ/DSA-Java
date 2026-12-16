package Algorithms.MathematicalAlgorithms;


public class Combinatorics {

    public static long factorial(int n) {

        if (n < 0) {
            throw new IllegalArgumentException(
                "n must be non-negative"
            );
        }

        long result = 1;

        for (int i = 2; i <= n; i++) {
            result *= i;
        }

        return result;
    }

    public static long permutation(int n, int r) {

        if (n < 0 || r < 0 || r > n) {
            return 0;
        }

        long result = 1;

        for (int i = 0; i < r; i++) {
            result *= (n - i);
        }

        return result;
    }

    public static long combination(int n, int r) {

        if (n < 0 || r < 0 || r > n) {
            return 0;
        }

        r = Math.min(r, n - r);

        long result = 1;

        for (int i = 1; i <= r; i++) {
            result = result * (n - r + i) / i;
        }

        return result;
    }

    public static void main(String[] args) {

        System.out.println("Factorial: " + factorial(5));
        System.out.println("Permutation: " + permutation(5, 2));
        System.out.println("Combination: " + combination(5, 2));
    }
}
