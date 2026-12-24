package ARRAYS;

import java.util.Scanner;

public class TakingInput {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter Array Size : ");
      int n = sc.nextInt();
      int[] arr = new int[n]; // java me array declaration aise hi karte hain 
      // input
      System.out.println("Enter Array Elements :");
      for(int i=0; i<n; i++){
        arr[i] = sc.nextInt();
      }
      // output
      for(int i=0; i<n; i++){
        System.out.println(arr[i]*2+" ");
      }
    }
}
