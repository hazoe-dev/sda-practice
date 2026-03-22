package dev.hazoe.exercise.algorithms.string;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AnagramValidatorTest {

    @Test
    void isValidAnagram_WithAscii_returnTrue() {
        assertTrue(AnagramValidator
                .isValidAnagramWithAscii("anagram", "nagaram"));
    }

    @Test
    void isValidAnagram_WithAscii_returnFalse() {
        assertFalse(AnagramValidator
                .isValidAnagramWithAscii("rat", "car"));
    }

    @Test
    void isValidAnagram_WithAscii_returnFalse_inputsAreDifferentLength() {
        assertFalse(AnagramValidator
                .isValidAnagramWithAscii("a", "car"));
    }

    @Test
    void isValidAnagram_WithAscii_returnTrue_inputsAreEmpty() {
        assertTrue(AnagramValidator
                .isValidAnagramWithAscii("", ""));
    }

    @Test
    void isValidAnagramWithUnicode_returnTrue() {
        assertTrue(AnagramValidator
                .isValidAnagramWithUnicode("an`agram", "n`agaram"));
    }

    @Test
    void isValidAnagramWithUnicode_returnFalse() {
        assertFalse(AnagramValidator
                .isValidAnagramWithUnicode("an@agram", "n`agaram"));
    }

    @Test
    void isValidAnagramWithEqualComparison_returnTrue() {
        assertTrue(AnagramValidator
                .isValidAnagramWithEqualComparison("an`agram", "n`agaram"));
    }

    @Test
    void isValidAnagramWithEqualComparison_returnFalse() {
        assertFalse(AnagramValidator
                .isValidAnagramWithEqualComparison("an@agram", "n`agaram"));
    }
}