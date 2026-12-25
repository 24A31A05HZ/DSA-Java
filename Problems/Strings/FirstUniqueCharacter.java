package Problems.Strings;


public class FirstUniqueCharacter {

    public static int firstUniqChar(String s) {

        int[] frequency = new int[26];

        // First pass: Count frequencies
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            frequency[ch - 'a']++;
        }

        // Second pass: Find first unique character
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (frequency[ch - 'a'] == 1) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        String s = "leetcode";

        System.out.println(firstUniqChar(s));
    }
}