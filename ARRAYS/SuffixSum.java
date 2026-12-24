package ARRAYS;

import java.util.Scanner;

public class SuffixSum {
   
    static void printArray(int[] arr){
        for(int i = 0; i < arr.length; i++){
        System.out.println(arr[i] + " ");
        }
        System.out.println();
}

static int[] makeSuffixSumArray(int[] arr){
        int n = arr.length;
        for(int i = n-2; i >= 0; i--){
            arr[i] += arr[i+1];
        }
        return arr;
    }


    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter array size: ");
    int n = sc.nextInt();
    int[] arr = new int[n];

    System.out.println("Enter " + n + " element: ");
    for(int i = 0; i<n; i++){
    arr[i] = sc.nextInt();
    }

    System.out.println("Input Array: ");
    printArray(arr);

    makeSuffixSumArray(arr);
    System.out.println("Suffix Sum Array: ");
    printArray(arr);
    } 
}
