package dev.hazoe.exercise.algorithms.string.hashmap_counting;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FirstUniqueCharTest {


    @Test
    void getFirstUniqueChar_whenFoundIndex() {
        int result =  FirstUniqueChar.getFirstUniqueChar("Hello");
        assertEquals(0, result);
    }
    @Test
    void getFirstUniqueChar_whenNotFoundIndex() {
        int result =  FirstUniqueChar.getFirstUniqueChar("meme");
        assertEquals(-1, result);
    }
}