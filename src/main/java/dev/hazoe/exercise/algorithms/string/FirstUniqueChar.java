package dev.hazoe.exercise.algorithms.string;

import java.util.HashMap;
/*
    HashMap Counting Pattern
 */
public class FirstUniqueChar {
    public static int  getFirstUniqueChar(String str) {
        HashMap<Character, Integer> map = new HashMap<Character, Integer>();
        for(char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for( int i = 0; i < str.length(); i++ ) {
            if(map.get(str.charAt(i)) == 1) return i;
        }
        return -1;
    }
}
