package dev.hazoe.exercise.algorithms.string.hashmap_counting;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestSubstringTest {

    @Test
    void getLengthOfLongestSubstringWithoutRepeat_allRepeat() {
        assertEquals(1,
                LongestSubstring
                        .getLengthOfLongestSubstringWithoutRepeat("aaa"));
    }

    @Test
    void getLengthOfLongestSubstringWithoutRepeat_repeatAtStartPart() {
        assertEquals(5,
                LongestSubstring
                        .getLengthOfLongestSubstringWithoutRepeat("abbcdef"));
    }

    @Test
    void getLengthOfLongestSubstringWithoutRepeat_repeatAtEndPart() {
        assertEquals(4,
                LongestSubstring
                        .getLengthOfLongestSubstringWithoutRepeat("abcddef"));
    }

    @Test
    void getLengthOfLongestSubstringWithoutRepeat_repeatAtEnd() {
        assertEquals(4,
                LongestSubstring
                        .getLengthOfLongestSubstringWithoutRepeat("abcddefff"));
    }

    @Test
    void getLengthOfLongestSubstringWithoutRepeat_repeatingHasSpace() {
        assertEquals(3,
                LongestSubstring
                        .getLengthOfLongestSubstringWithoutRepeat("abcabcbb"));
    }
}