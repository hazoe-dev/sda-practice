package dev.hazoe.exercise.algorithms.string;

import java.util.HashMap;
import java.util.Map;
/*
    Sliding Window Pattern
 */
public class LongestSubstring {
    //in a window, there is not the repeated character
    public static int getLengthOfLongestSubstringWithoutRepeat(String input) {
       int maxLength = 0;

       // Map is stored the lastest index for each character
        Map<Character, Integer> seen = new HashMap<>();

        // start left for window
        int left = 0;
        // extend right for window
        for (int right = 0; right < input.length(); right++) {
            char c = input.charAt(right);

            // shrink left for window if the character has been seen
            if(seen.containsKey(c)) {
                left = Math.max(left, seen.get(c) + 1); // remove this character from window
            }

            // update the latest index for character, the right is valid because condition checks when shrinking left
            seen.put(c, right);

            // update maxLength
            maxLength = Math.max(maxLength, right - left + 1);
        }

       return maxLength;
    }
}
