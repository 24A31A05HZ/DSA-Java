package Problems.Strings;
import java.util.*;

public class WordPattern {

    public static boolean wordPattern(String pattern, String s) {

        String[] words = s.split(" ");

        if (pattern.length() != words.length) {
            return false;
        }

        Map<Character, String> mapPW = new HashMap<>();
        Map<String, Character> mapWP = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {

            char ch = pattern.charAt(i);
            String word = words[i];

            if (mapPW.containsKey(ch)) {

                if (!mapPW.get(ch).equals(word)) {
                    return false;
                }
            }
            else {
                mapPW.put(ch, word);
            }

            if (mapWP.containsKey(word)) {

                if (mapWP.get(word) != ch) {
                    return false;
                }
            }
            else {
                mapWP.put(word, ch);
            }
        }

        return true;
    }

    public static void main(String[] args) {

        String pattern = "abba";
        String s = "dog cat cat dog";

        System.out.println(wordPattern(pattern, s));
    }
}