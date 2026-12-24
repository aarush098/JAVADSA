package ARRAYS;

import java.util.Scanner;

public class SecondSmallestElement {

    static int findMin(int[] arr){
    int min = Integer.MAX_VALUE;
    for(int i = 0; i < arr.length; i++){
      if(arr[i] < min){
        min = arr[i];
      }
    }
    return min;
   } 

   static int findSecondMin(int[] arr){
    int min= findMin(arr);
    int secondMin = Integer.MAX_VALUE;
    for(int i = 0; i< arr.length; i++){
      if(arr[i] > min && arr[i]< secondMin){
        secondMin = arr[i];
      }
    }
    
    return (secondMin == Integer.MAX_VALUE) ? -1 : secondMin;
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
    
    int result = findSecondMin(arr);
    if(result == -1){
        System.out.println("No second minimum element found.");
    } else {
     System.out.println("Second minimum element: " + result); 
    }
   } 
}
