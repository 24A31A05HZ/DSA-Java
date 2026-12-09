package Algorithms.MathematicalAlgorithms;



public class EuclideanAlgorithm {

    public static int gcd(int a, int b) {

        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {

            int remainder = a % b;

            a = b;
            b = remainder;
        }

        return a;
    }

    public static void main(String[] args) {

        int a = 48;
        int b = 18;

        System.out.println("GCD: " + gcd(a, b));
    }
}
