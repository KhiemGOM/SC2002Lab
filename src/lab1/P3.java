package lab1;

import java.util.Scanner;

public class P3 {
    private static final double RATE = 1.82;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();
        int increment = sc.nextInt();

        if (increment <= 0 || start > end) {
            System.out.println("Error input!!");
            sc.close();
            return;
        }

        System.out.println("FOR LOOP");
        printHeader();
        for (int us = start; us <= end; us += increment) {
            printRow(us);
        }

        System.out.println("WHILE LOOP");
        printHeader();
        int usWhile = start;
        while (usWhile <= end) {
            printRow(usWhile);
            usWhile += increment;
        }

        System.out.println("DO-WHILE LOOP");
        printHeader();
        int usDo = start;
        do {
            printRow(usDo);
            usDo += increment;
        } while (usDo <= end);

        sc.close();
    }

    private static void printHeader() {
        System.out.println("US$  S$");
        System.out.println("--------------");
    }

    private static void printRow(int us) {
        System.out.println(us + "  " + (us * RATE));
    }
}
