package dev.hazoe.exercise.algorithms.string;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class AnagramValidator {
    // O(1)
    public static boolean isValidAnagramWithAscii(String s, String t) {
        // Step 1: Different lengths → cannot be an anagram
        if(s.length() != t.length()) return false;

        s = s.toLowerCase();
        t = t.toLowerCase();

        // Step 2: Use int[26] to count characters
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++; // +1 for s
            freq[t.charAt(i) - 'a']--; // -1 for t
        }

        // Step 3: If all == 0 → anagram
        for (int count : freq) {
            if (count != 0) return false;
        }
        return true;
    }

    // O(1)
    public static boolean isValidAnagramWithUnicode(String s, String t) {
        if(s.length() != t.length()) return false;
        Map<Character, Integer> freq = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            freq.put(s.charAt(i), freq.getOrDefault(s.charAt(i), 0) + 1);
            freq.put(t.charAt(i), freq.getOrDefault(t.charAt(i), 0) - 1);
        }

        for (var entry : freq.entrySet()) {
            if (entry.getValue() != 0) return false;
        }

        return true;
    }

    // O(n log n)
    public static boolean isValidAnagramWithEqualComparison(String s, String t) {
        if(s.length() != t.length()) return false;
        char[] arr1 = s.toCharArray();
        char[] arr2 = t.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        return Arrays.equals(arr1, arr2);
    }
}
