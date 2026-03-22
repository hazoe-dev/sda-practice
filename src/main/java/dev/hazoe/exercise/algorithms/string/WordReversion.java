package dev.hazoe.exercise.algorithms.string;
/*
    StringBuilder pattern
 */
public class WordReversion {
    public static String reverseWords(String s) {
        // Step 1: separate words, automatically remove extra spaces
        String[] words = s.trim().split("\\s+"); // one or more spaces

        // Step 2: use StringBuilder to build result from the end to the beginning
        StringBuilder sb = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);
            if (i > 0) sb.append(" ");
        }
        return sb.toString();
    }
}
