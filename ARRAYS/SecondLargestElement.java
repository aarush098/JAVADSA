package ARRAYS;

import java.util.Scanner;

public class SecondLargestElement {
    // public static void main(String[] args) {
    //   int[] arr = {-9, -5, -2, -67, -2, -3};
    //     int max = Integer.MIN_VALUE;
    //     for(int i=0; i<arr.length; i++){
    //         if(arr[i]>max) max = arr[i];
    //     }
    //   int smax = Integer.MIN_VALUE;
    //     for(int i=0; i<arr.length; i++){
    //         if(arr[i]>smax && arr[i]!=max)
    //          smax = arr[i];
    //     }
    //     System.out.println(max); 
    //     System.out.println(smax);
    // }  

   static int findMax(int[] arr){
    int mx = Integer.MIN_VALUE;
    for(int i = 0; i< arr.length; i++){
      if(arr[i] > mx){
        mx = arr[i];
      }
    }
    return mx;
   } 

   static int findSecondMax(int[] arr){
    int mx = findMax(arr);

    for(int i = 0; i< arr.length; i++){
      if(arr[i] == mx){
        arr[i] = Integer.MIN_VALUE;
      }
    }

    int secondMax = findMax(arr);

    return secondMax;
   }

   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter array size: ");
    int n = sc.nextInt();
    int[] arr = new int[n];

    System.out.print("Enter " + n + " element: ");
    for(int i = 0; i<n; i++){
    arr[i] = sc.nextInt();
    }

    System.out.println("Second Maximum Element: " + findSecondMax(arr));
   
  }
}
// Find the second largest element of the given array
