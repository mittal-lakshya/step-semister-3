public class Question_4 {

    public static char findFirstNonRepeatingChar(String text) {

        int[] frequency = new int[256];

        // Count frequency of every character
        for (int i = 0; i < text.length(); i++) {

            char character = text.charAt(i);

            frequency[character]++;
        }

        // Find first character with frequency 1
        for (int i = 0; i < text.length(); i++) {

            char character = text.charAt(i);

            if (frequency[character] == 1) {
                return character;
            }
        }

        return '\0';
    }


    public static void main(String[] args) {

        String text = "swiss";

        char result = findFirstNonRepeatingChar(text);

        if (result == '\0') {

            System.out.println(
                    "No Non-Repeating Character Found"
            );

        } else {

            System.out.println(
                    "First Non-Repeating Character: '"
                    + result
                    + "'"
            );
        }
    }
}