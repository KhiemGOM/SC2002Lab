package lab2;

import java.util.Scanner;

public class Lab2AllTasks {
    public static void main(String[] args) {
        int choice;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("Perform the following methods:");
            System.out.println("1: multiplication test");
            System.out.println("2: quotient using division by subtraction");
            System.out.println("3: remainder using division by subtraction");
            System.out.println("4: count the number of digits");
            System.out.println("5: position of a digit");
            System.out.println("6: extract all odd digits");
            System.out.println("7: quit");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    mulTest();
                    break;
                case 2:
                    System.out.print("m: ");
                    int mDiv = sc.nextInt();
                    System.out.print("n: ");
                    int nDiv = sc.nextInt();
                    System.out.println(mDiv + "/" + nDiv + " = " + divide(mDiv, nDiv));
                    break;
                case 3:
                    System.out.print("m: ");
                    int mMod = sc.nextInt();
                    System.out.print("n: ");
                    int nMod = sc.nextInt();
                    System.out.println(mMod + " % " + nMod + " = " + modulus(mMod, nMod));
                    break;
                case 4:
                    System.out.print("n: ");
                    int nCount = sc.nextInt();
                    if (nCount < 0) {
                        System.out.println("Error input!!");
                    } else {
                        System.out.println("count = " + countDigits(nCount));
                    }
                    break;
                case 5:
                    System.out.print("n: ");
                    int nPos = sc.nextInt();
                    System.out.print("digit: ");
                    int digit = sc.nextInt();
                    System.out.println("position = " + position(nPos, digit));
                    break;
                case 6:
                    System.out.print("n: ");
                    long nOdd = sc.nextLong();
                    if (nOdd < 0) {
                        System.out.println("oddDigits = Error input!!");
                    } else {
                        System.out.println("oddDigits = " + extractOddDigits(nOdd));
                    }
                    break;
                case 7:
                    System.out.println("Program terminating ....");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice < 7);
    }

    public static void mulTest() {
        Scanner sc = new Scanner(System.in);
        int[][] questions = new int[5][2];
        for (int i = 0; i < 5; i++) {
            questions[i][0] = (int) (Math.random() * 9) + 1;
            questions[i][1] = (int) (Math.random() * 9) + 1;
        }

        int correct = runMulTest(sc, questions);
        System.out.println(correct + " answers out of 5 are correct.");
    }

    static int runMulTest(Scanner sc, int[][] questions) {
        int correct = 0;
        for (int i = 0; i < questions.length; i++) {
            int a = questions[i][0];
            int b = questions[i][1];
            System.out.print("How much is " + a + " times " + b + "? ");
            int answer = sc.nextInt();
            if (answer == a * b) {
                correct++;
            }
        }
        return correct;
    }

    public static int divide(int m, int n) {
        int quotient = 0;
        while (m >= n) {
            m -= n;
            quotient++;
        }
        return quotient;
    }

    public static int modulus(int m, int n) {
        while (m >= n) {
            m -= n;
        }
        return m;
    }

    public static int countDigits(int n) {
        if (n == 0) {
            return 1;
        }

        int count = 0;
        while (n > 0) {
            n /= 10;
            count++;
        }
        return count;
    }

    public static int position(int n, int digit) {
        int pos = 1;
        while (n > 0) {
            if (n % 10 == digit) {
                return pos;
            }
            n /= 10;
            pos++;
        }
        return -1;
    }

    public static long extractOddDigits(long n) {
        long place = 1;
        long result = 0;
        boolean foundOdd = false;

        while (n > 0) {
            long d = n % 10;
            if (d % 2 == 1) {
                result += d * place;
                place *= 10;
                foundOdd = true;
            }
            n /= 10;
        }

        return foundOdd ? result : -1;
    }
}
