package ARRAYS;

import java.util.Scanner;

public class RangeQuery {

    static void printArray(int[] arr){
        for(int i = 0; i < arr.length; i++){
        System.out.println(arr[i] + " ");
        }
        System.out.println();
    }

    static int[] makePrefixSumArray(int[] arr){
    int n = arr.length;
    for(int i = 1; i < n; i++){
        arr[i] += arr[i-1];
    }
    return arr;
}


    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter array size: ");
    int n = sc.nextInt();
    int[] arr = new int[n +1];

    System.out.println("Enter " + n + " element: ");
    for(int i = 0; i<n; i++){
    arr[i] = sc.nextInt();
    }

  int[] prefSum = makePrefixSumArray(arr);


    System.out.println("Enter number of queries: ");
    int q = sc.nextInt();

    while(q-- > 0){
       System.out.println("Enter range");
       int l = sc.nextInt();
       int r = sc.nextInt();

       int ans = (l > 0) ? prefSum[r] - prefSum[l-1] : prefSum[r];

       System.out.println("Sum " + ans);
    }
    } 
}
