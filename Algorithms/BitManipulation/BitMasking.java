package Algorithms.BitManipulation;


public class BitMasking {

    public static void main(String[] args) {

        int mask = 0;

        // Enable A (bit 0)
        mask |= (1 << 0);

        // Enable C (bit 2)
        mask |= (1 << 2);

        // Enable D (bit 3)
        mask |= (1 << 3);

        System.out.println("Mask: " + mask);

        // Check whether C is enabled
        boolean isCEnabled = (mask & (1 << 2)) != 0;

        System.out.println("C Enabled: " + isCEnabled);

        // Disable C
        mask &= ~(1 << 2);

        System.out.println("After disabling C: " + mask);

        // Toggle B
        mask ^= (1 << 1);

        System.out.println("After toggling B: " + mask);
    }
}
