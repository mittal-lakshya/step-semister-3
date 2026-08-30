public class Question_4 {

    public static String normalizeCode(String raw) {

        String code = raw.trim();

        if (code.length() < 3) {
            return code;
        }

        String publisherCode =
                code.substring(0, 3).toUpperCase();

        String remaining =
                code.substring(3);

        return publisherCode + remaining;
    }


    public static String validateAndFormat(String code) {

        
        if (code.length() != 13) {
            return "Invalid: wrong length";
        }


        
        for (int i = 0; i < 3; i++) {

            if (!Character.isLetter(code.charAt(i))) {

                return "Invalid: publisher code must be 3 letters";
            }
        }


        
        for (int i = 3; i < code.length(); i++) {

            if (!Character.isDigit(code.charAt(i))) {

                return "Invalid: body must contain only digits";
            }
        }


        String publisherCode =
                code.substring(0, 3);

        String year =
                code.substring(3, 7);

        String catalog =
                code.substring(7, 13);


        
        System.out.printf(
                "[%s] YEAR: %s | CATALOG: %s%n",
                publisherCode,
                year,
                catalog
        );

        return "Valid";
    }


    public static void main(String[] args) {

        String rawCode =
                " pen2026004251 ";

        String normalizedCode =
                normalizeCode(rawCode);

        String result =
                validateAndFormat(normalizedCode);

        if (!result.equals("Valid")) {
            System.out.println(result);
        }
    }
}