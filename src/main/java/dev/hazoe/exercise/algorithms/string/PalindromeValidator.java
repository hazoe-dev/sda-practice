package dev.hazoe.exercise.algorithms.string;
/*
    Two Pointers Pattern
 */
public class PalindromeValidator {

    public static boolean isValidPalindrome(String str) {
        // normalize
        str = str.toLowerCase();

        // 2 pointers
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            // remove special characters
            while (left < right && !Character.isLetterOrDigit(str.charAt(left)) ) left++;
            while (left < right && !Character.isLetterOrDigit(str.charAt(right)) ) right--;

            // check condition from two sides
            if (str.charAt(left++) != str.charAt(right--)) return false;
        }

        return true;
    }
}
