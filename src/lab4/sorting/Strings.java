package lab4.sorting;

import java.util.Scanner;

public class Strings {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("How many strings do you want to sort? ");
        int size = scan.nextInt();
        scan.nextLine();

        String[] words = new String[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter string " + (i + 1) + ": ");
            words[i] = scan.nextLine();
        }

        Sorting.insertionSort(words);

        System.out.println("Sorted strings (descending):");
        for (String w : words) {
            System.out.print(w + " ");
        }
        System.out.println();
    }
}
