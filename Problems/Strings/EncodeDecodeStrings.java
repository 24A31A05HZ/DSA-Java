package Problems.Strings;
import java.util.*;

public class EncodeDecodeStrings {

    public static String encode(List<String> strs) {

        StringBuilder result = new StringBuilder();

        for (String str : strs) {

            result.append(str.length())
                  .append("#")
                  .append(str);
        }

        return result.toString();
    }

    public static List<String> decode(String encoded) {

        List<String> result = new ArrayList<>();

        int i = 0;

        while (i < encoded.length()) {

            int j = i;

            // Find delimiter
            while (encoded.charAt(j) != '#') {
                j++;
            }

            // Extract length
            int length = Integer.parseInt(
                encoded.substring(i, j)
            );

            // Extract original string
            int start = j + 1;
            int end = start + length;

            result.add(encoded.substring(start, end));

            i = end;
        }

        return result;
    }

    public static void main(String[] args) {

        List<String> input = Arrays.asList(
            "hello", "world", "java"
        );

        String encoded = encode(input);

        System.out.println("Encoded: " + encoded);

        List<String> decoded = decode(encoded);

        System.out.println("Decoded: " + decoded);
    }
}