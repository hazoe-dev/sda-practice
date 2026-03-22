package dev.hazoe.exercise.algorithms.string.hashmap_counting;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WordReversionTest {

    @Test
    void reverseWords_inputWithoutRedundantSpace() {
        assertEquals("blue is sky the",
                WordReversion.reverseWords("the sky is blue"));
    }
    @Test
    void reverseWords_inputWithRedundantSpace() {
        assertEquals("world hello",
                WordReversion.reverseWords("  hello   world "));
    }

    @Test
    void reverseWords_inputWithOneWord() {
        assertEquals("world",
                WordReversion.reverseWords("  world   "));
    }

    @Test
    void reverseWords_inputEmpty() {
        assertEquals("",
                WordReversion.reverseWords(" "));
    }
}