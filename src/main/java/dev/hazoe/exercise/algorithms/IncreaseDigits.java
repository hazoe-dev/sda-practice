package dev.hazoe.exercise.algorithms;

public class IncreaseDigits {
    public static int countTransformSteps(String S, String T) {
        int n = S.length();
        // get distance for transformation of each num
        int[] d = new int[n];
        for (int i = 0; i < n; i++) {
            d[i] = (T.charAt(i) - S.charAt(i) + 10) % 10;
        }

        // get times for transformation of each num
        // distance at i = time at [i-1] + Times at [i]
        int[] t = new int[n - 1];
        t[0] = d[0];
        for (int i = 1; i < n - 1; i++) {
            t[i] = (d[i] - t[i - 1] + 10) % 10;
        }
        if(t[n - 2] != d[n - 1]) return -1;

        int total =0;
        for (int step : t) total+=step;
        return total;
    }

    public static void main(String[] args) {
        System.out.println(countTransformSteps("111","111"));
        System.out.println(countTransformSteps("13471","59604"));
        System.out.println(countTransformSteps("115","116"));
    }
}
