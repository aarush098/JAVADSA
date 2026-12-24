package ARRAYS;

import java.util.Scanner;

public class FindUnique {
    static int findUnique(int[] arr) {
        int unique = 0;
        for (int value : arr) {
            unique ^= value;
        }
        return unique;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Unique element: " + findUnique(arr));
    }
}

// Find the unique number in a given array where all the element are being repeated twice with one value being unique.