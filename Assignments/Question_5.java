import java.util.HashMap;
import java.util.Map;

public class Question_5 {

    public static void printFilteredWordFrequency(String feedback) {

        String[] stopWords = {
                "the", "was", "and", "a", "is", "of", "in"
        };

        String cleanedText =
                feedback.toLowerCase()
                        .replace(".", "")
                        .replace(",", "");

        String[] words =
                cleanedText.split("\\s+");

        HashMap<String, Integer> frequency =
                new HashMap<>();


        
        for (int i = 0; i < words.length; i++) {

            String word = words[i];

            boolean isStopWord = false;

            for (int j = 0; j < stopWords.length; j++) {

                if (word.equals(stopWords[j])) {
                    isStopWord = true;
                    break;
                }
            }

            if (!isStopWord && !word.isEmpty()) {

                if (frequency.containsKey(word)) {

                    frequency.put(
                            word,
                            frequency.get(word) + 1
                    );

                } else {

                    frequency.put(word, 1);
                }
            }
        }


        
        Map.Entry<String, Integer>[] entries =
                new Map.Entry[frequency.size()];

        int index = 0;

        for (Map.Entry<String, Integer> entry
                : frequency.entrySet()) {

            entries[index] = entry;
            index++;
        }


        
        for (int i = 0; i < entries.length - 1; i++) {

            for (int j = i + 1; j < entries.length; j++) {

                if (entries[j].getValue()
                        > entries[i].getValue()) {

                    Map.Entry<String, Integer> temp =
                            entries[i];

                    entries[i] = entries[j];
                    entries[j] = temp;
                }
            }
        }


        
        for (int i = 0; i < entries.length; i++) {

            System.out.println(
                    entries[i].getKey()
                    + ": "
                    + entries[i].getValue()
            );
        }
    }


    public static void main(String[] args) {

        String feedback =
                "The mentor was great, the session was great and clear.";

        printFilteredWordFrequency(feedback);
    }
}