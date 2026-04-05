package lab1;

import java.util.Scanner;

public class P4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int height = sc.nextInt();

        if (height <= 0) {
            System.out.println("Error input!!");
            sc.close();
            return;
        }

        for (int row = 1; row <= height; row++) {
            for (int block = 1; block <= row; block++) {
                boolean useAA = (row % 2 == 1 && block % 2 == 1) || (row % 2 == 0 && block % 2 == 0);
                if (useAA) {
                    System.out.print("AA");
                } else {
                    System.out.print("BB");
                }
            }
            System.out.println();
        }

        sc.close();
    }
}
