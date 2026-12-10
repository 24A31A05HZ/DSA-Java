package Algorithms.MathematicalAlgorithms;
import java.util.Arrays;

public class SieveOfEratosthenes {

    public static void findPrimes(int n) {

        if (n < 2) {
            System.out.println("No prime numbers");
            return;
        }

        boolean[] isPrime = new boolean[n + 1];

        Arrays.fill(isPrime, true);

        isPrime[0] = false;
        isPrime[1] = false;

        for (int i = 2; i <= n / i; i++) {

            if (isPrime[i]) {

                for (int j = i * i; j <= n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        for (int i = 2; i <= n; i++) {

            if (isPrime[i]) {
                System.out.print(i + " ");
            }
        }
    }

    public static void main(String[] args) {

        findPrimes(30);
    }
}
