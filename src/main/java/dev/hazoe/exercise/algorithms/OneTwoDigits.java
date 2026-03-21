package dev.hazoe.exercise.algorithms;

public class OneTwoDigits {
    public static String getMaxEvenDigits(String digits) {
        long count1 = digits.chars().filter(value -> value == '1').count();
        long count2 = digits.chars().filter(value -> value == '2').count();

        if (count1 % 2 == 1) digits = removeOne(digits, '1');
        if (count2 % 2 == 1) digits = removeOne(digits, '2');

        return digits;
    }

    private static String removeOne(String digits, char c) {
        for (int i = 0; i < digits.length()-1; i++) {
            if (digits.charAt(i) == c && digits.charAt(i + 1) > c) {
                return digits.substring(0, i) + digits.substring(i + 1);
            }
        }

        int lastDigit = digits.lastIndexOf(c);
        return digits.substring(0, lastDigit)+digits.substring(lastDigit+1);
    }

    public static void main(String[] args) {
        System.out.println(getMaxEvenDigits("111"));
        System.out.println(getMaxEvenDigits("121212"));
        System.out.println(getMaxEvenDigits("2121122"));
        System.out.println("111".lastIndexOf('1'));
        System.out.println("111".substring(3));
    }
}
