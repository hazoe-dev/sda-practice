package dev.hazoe.exercise.algorithms.string.hashmap_counting;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PalindromeValidatorTest {
    @Test
    void isPalindrome_inputValid_oneCharacter() {
        assertTrue(PalindromeValidator.isValidPalindrome("a"));
    }

    @Test
    void isPalindrome_inputValid_noSpecialCharacters_oddLength() {
        assertTrue(PalindromeValidator.isValidPalindrome("ana"));
    }

    @Test
    void isPalindrome_inputValid_noSpecialCharacters() {
        assertTrue(PalindromeValidator.isValidPalindrome("noon"));
    }

    @Test
    void isPalindrome_inputValid_oneSpecialCharacter() {
        assertTrue(PalindromeValidator.isValidPalindrome("noon!"));
    }

    @Test
    void isPalindrome_inputValid_hasSpecialCharacters() {
        assertTrue(PalindromeValidator.isValidPalindrome("A man, a plan, a canal: Panama"));
    }

    @Test
    void isValidPalindrome_inputEmpty() {
        assertTrue(PalindromeValidator.isValidPalindrome(""));
    }

    @Test
    void isValidPalindrome_inputSpace() {
        assertTrue(PalindromeValidator.isValidPalindrome(" "));
    }


    @Test
    void isValidPalindrome_inputInvalid_withNumberAndLetter() {
        assertFalse(PalindromeValidator.isValidPalindrome("A1"));
    }
}