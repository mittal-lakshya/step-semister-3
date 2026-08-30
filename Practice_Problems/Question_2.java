public class Question_2 {

    // Iterative approach
    public static boolean isPalindromeIterative(String text) {

        int left = 0;
        int right = text.length() - 1;

        while (left < right) {

            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }


    // Recursive approach
    public static boolean isPalindromeRecursive(String text) {

        return checkRecursive(text, 0, text.length() - 1);
    }

    public static boolean checkRecursive(
            String text,
            int left,
            int right) {

        if (left >= right) {
            return true;
        }

        if (text.charAt(left) != text.charAt(right)) {
            return false;
        }

        return checkRecursive(text, left + 1, right - 1);
    }


    // Array reversal approach
    public static boolean isPalindromeArrayReversal(String text) {

        char[] characters = text.toCharArray();

        char[] reversed = new char[characters.length];

        for (int i = 0; i < characters.length; i++) {
            reversed[i] = characters[characters.length - 1 - i];
        }

        for (int i = 0; i < characters.length; i++) {

            if (characters[i] != reversed[i]) {
                return false;
            }
        }

        return true;
    }


    public static void main(String[] args) {

        String text = "madam";

        boolean iterative = isPalindromeIterative(text);
        boolean recursive = isPalindromeRecursive(text);
        boolean arrayReversal = isPalindromeArrayReversal(text);

        System.out.println(
                "Iterative: "
                + (iterative ? "Palindrome" : "Not Palindrome")
        );

        System.out.println(
                "Recursive: "
                + (recursive ? "Palindrome" : "Not Palindrome")
        );

        System.out.println(
                "Array Reversal: "
                + (arrayReversal ? "Palindrome" : "Not Palindrome")
        );
    }
}