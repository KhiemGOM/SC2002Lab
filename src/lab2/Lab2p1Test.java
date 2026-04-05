package lab2;

import java.util.Scanner;

public class Lab2p1Test {
    public static void main(String[] args) {
        testMulTestCases();
        testDivideCases();
        testModulusCases();
        testCountDigitsCases();
        testPositionCases();
        testExtractOddDigitsCases();
    }

    private static void testMulTestCases() {
        int[][] questions = {
            {2, 3}, {4, 5}, {6, 7}, {8, 9}, {3, 3}
        };

        int wrongAll = Lab2p1.runMulTest(new Scanner("0 0 0 0 0"), questions);
        int oneCorrect = Lab2p1.runMulTest(new Scanner("6 0 0 0 0"), questions);
        int moreThanOne = Lab2p1.runMulTest(new Scanner("6 20 42 0 0"), questions);

        System.out.println("mulTest case1 (5 wrong): " + wrongAll);
        System.out.println("mulTest case2 (1 correct): " + oneCorrect);
        System.out.println("mulTest case3 (>1 correct): " + moreThanOne);
    }

    private static void testDivideCases() {
        System.out.println("4/7 = " + Lab2p1.divide(4, 7));
        System.out.println("7/7 = " + Lab2p1.divide(7, 7));
        System.out.println("25/7 = " + Lab2p1.divide(25, 7));
    }

    private static void testModulusCases() {
        System.out.println("4 % 7 = " + Lab2p1.modulus(4, 7));
        System.out.println("7 % 7 = " + Lab2p1.modulus(7, 7));
        System.out.println("25 % 7 = " + Lab2p1.modulus(25, 7));
    }

    private static void testCountDigitsCases() {
        int n1 = -12;
        if (n1 < 0) {
            System.out.println("n: -12 -> Error input!!");
        }
        System.out.println("n: 123 -> count = " + Lab2p1.countDigits(123));
        System.out.println("n: 121456 -> count = " + Lab2p1.countDigits(121456));
    }

    private static void testPositionCases() {
        System.out.println("n: 12345, digit: 3 -> position = " + Lab2p1.position(12345, 3));
        System.out.println("n: 123, digit: 4 -> position = " + Lab2p1.position(123, 4));
        System.out.println("n: 12145, digit: 1 -> position = " + Lab2p1.position(12145, 1));
    }

    private static void testExtractOddDigitsCases() {
        System.out.println("n: 12345 -> oddDigits = " + Lab2p1.extractOddDigits(12345));
        System.out.println("n: 54123 -> oddDigits = " + Lab2p1.extractOddDigits(54123));
        System.out.println("n: 246 -> oddDigits = " + Lab2p1.extractOddDigits(246));
        System.out.println("n: -12 -> oddDigits = Error input!!");
    }
}
