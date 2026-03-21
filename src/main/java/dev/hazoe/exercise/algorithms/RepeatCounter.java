package dev.hazoe.exercise.algorithms;

import java.util.Arrays;

public class RepeatCounter {
    public static boolean isValid(int[] values, int maxValue, int maxTimes) {
        int[] count = new int[maxValue+1]; // for 0..maxValue
        for (int value : values) {
            if(value > maxValue) return false;
            if(count[value]++ > maxTimes) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        int[] values = new int[]{1, 1, 5, 4};
        int maxValue = 4;
        int maxTimes = 2;
        System.out.print(Arrays.toString(values) + " ");
        System.out.println("\n " +
                "The above array only contains values are smaller than " + maxValue +
                " and " + maxTimes + " times: " + isValid(values, maxValue, maxTimes)
        );
    }
}
