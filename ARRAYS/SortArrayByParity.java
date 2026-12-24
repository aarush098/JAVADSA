package ARRAYS;

import java.util.Scanner;

public class SortArrayByParity {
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

    static void sortArrayByParity(int[] arr){
       int n = arr.length;
       int left = 0, right = n-1;
       while(left < right){
        if(arr[left] % 2 == 1 && arr[right] % 2 == 0){
            swap(arr, left, right);
            left++;
            right--;
        }

        if(arr[left] % 2 == 0){
            left++;       
         }
         if(arr[right] % 2 == 1){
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
    sortArrayByParity(arr);
    System.out.println("Sorted array: ");
    printArray(arr);
    }
}
// given an array of integera 'a' move all the even integers at the begining of the array followed by all the odd integers. the relative oder of odd or even integers does not matter. return any array that satisfies the condition.