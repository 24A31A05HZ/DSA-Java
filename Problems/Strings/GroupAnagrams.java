package Problems.Strings;
import java.util.*;

public class GroupAnagrams {

    public static List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> map = new HashMap<>();

        for (String word : strs) {

            int[] frequency = new int[26];

            for (char ch : word.toCharArray()) {
                frequency[ch - 'a']++;
            }

            StringBuilder key = new StringBuilder();

            for (int count : frequency) {
                key.append('#').append(count);
            }

            map.computeIfAbsent(key.toString(),
                    k -> new ArrayList<>()).add(word);
        }

        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {

        String[] words = {
            "eat", "tea", "tan", "ate", "nat", "bat"
        };

        System.out.println(groupAnagrams(words));
    }
}
