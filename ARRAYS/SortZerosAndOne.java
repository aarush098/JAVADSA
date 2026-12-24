package ARRAYS;

import java.util.Scanner;

public class SortZerosAndOne {

    static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    //  methods 1

    // static void sortZerosAndOnes(int[] arr){
    //     int n = arr.length;
    //     int zeros = 0;
    //     //count number of zeros
    //     for(int i = 0; i < n; i++){
    //         if(arr[i] == 0){
    //             zeros++;
    //         }
    //     }

    //     // 0 to zeros-1 : 0, zeros to n-1 : 1
    //     for(int i = 0; i < n; i++){
    //         if(i< zeros){
    //             arr[i] = 0;
    //         } else {
    //             arr[i] = 1;
    //         }
    //     }


    // methods 2
      static void sortZerosAndOnes(int[] arr){
        int n = arr.length;

        int left = 0, right = n-1;

        while(left < right){
        if(arr[left] == 1 && arr[right] == 0){
            swap(arr, left, right);
            left++;
            right--;
        } 
        if(arr[left] == 0){
            left++;
        }   
        if(arr[right] == 1){
            right--;
        }
      }
    }

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter array size ");
    int n = sc.nextInt();
    int[] arr = new int[n];

    System.out.print("Enter " + n + " element: ");
    for(int i = 0; i<n; i++){
    arr[i] = sc.nextInt();
    }

    System.out.println("Original array");
    printArray(arr);
    sortZerosAndOnes(arr);
    System.out.println("Sorted array: ");
    printArray(arr);
    }
}
