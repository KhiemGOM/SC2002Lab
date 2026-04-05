package lab4.sorting;

import java.util.Scanner;

public class Numbers {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("How many numbers do you want to sort? ");
        int size = scan.nextInt();

        Integer[] numbers = new Integer[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scan.nextInt();
        }

        Sorting.insertionSort(numbers);

        System.out.println("Sorted numbers (descending):");
        for (Integer n : numbers) {
            System.out.print(n + " ");
        }
        System.out.println();
    }
}
