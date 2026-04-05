package lab1;

import java.util.Scanner;

public class P2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int salary = sc.nextInt();
        int merit = sc.nextInt();

        char grade;
        if (salary >= 500 && salary <= 649) {
            if (salary >= 600 && merit >= 10) {
                grade = 'B';
            } else {
                grade = 'C';
            }
        } else if (salary >= 650 && salary <= 799) {
            if (salary >= 700 && merit >= 20) {
                grade = 'A';
            } else {
                grade = 'B';
            }
        } else if (salary >= 800 && salary <= 899) {
            grade = 'A';
        } else {
            System.out.println("Error input!!");
            sc.close();
            return;
        }

        System.out.println("Grade " + grade);
        sc.close();
    }
}
