package Problems.Strings;


public class StringCompression {

    public static int compress(char[] chars) {

        int read = 0;
        int write = 0;

        while (read < chars.length) {

            char current = chars[read];
            int count = 0;

            // Count consecutive occurrences
            while (read < chars.length &&
                   chars[read] == current) {

                read++;
                count++;
            }

            // Write the character
            chars[write++] = current;

            // Write the frequency if greater than 1
            if (count > 1) {

                String frequency = String.valueOf(count);

                for (char digit : frequency.toCharArray()) {
                    chars[write++] = digit;
                }
            }
        }

        return write;
    }

    public static void main(String[] args) {

        char[] chars = {
            'a', 'a', 'a', 'b', 'b', 'c', 'c', 'c', 'c'
        };

        int length = compress(chars);

        System.out.println("Compressed length: " + length);

        System.out.print("Compressed string: ");

        for (int i = 0; i < length; i++) {
            System.out.print(chars[i]);
        }
    }
}
