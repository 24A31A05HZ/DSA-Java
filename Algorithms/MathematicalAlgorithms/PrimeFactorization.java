package Algorithms.MathematicalAlgorithms;


public class PrimeFactorization {

    public static void findFactors(int n) {

        if (n < 2) {
            System.out.println("No prime factors");
            return;
        }

        for (int i = 2; i <= n / i; i++) {

            while (n % i == 0) {

                System.out.print(i + " ");
                n /= i;
            }
        }

        if (n > 1) {
            System.out.print(n);
        }
    }

    public static void main(String[] args) {

        findFactors(84);
    }
}
