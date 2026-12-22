package Problems.Strings;


public class MinimumWindowSubstring {

    public static String minWindow(String s, String t) {

        if (s.length() < t.length() || t.isEmpty()) {
            return "";
        }

        int[] frequency = new int[128];

        for (char ch : t.toCharArray()) {
            frequency[ch]++;
        }

        int left = 0;
        int required = t.length();

        int minLength = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {

            char current = s.charAt(right);

            if (frequency[current] > 0) {
                required--;
            }

            frequency[current]--;

            // Shrink the window while all characters are present
            while (required == 0) {

                int windowLength = right - left + 1;

                if (windowLength < minLength) {
                    minLength = windowLength;
                    start = left;
                }

                char leftChar = s.charAt(left);

                frequency[leftChar]++;

                if (frequency[leftChar] > 0) {
                    required++;
                }

                left++;
            }
        }

        return minLength == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + minLength);
    }

    public static void main(String[] args) {

        String s = "ADOBECODEBANC";
        String t = "ABC";

        System.out.println(minWindow(s, t));
    }
}
