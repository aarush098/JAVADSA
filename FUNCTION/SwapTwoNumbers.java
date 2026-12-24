package FUNCTION;

import java.util.Scanner;

// public class SwapTwoNumbers {
//    public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     int a = sc.nextInt();
//     int b = sc.nextInt();
//     System.out.println(a+" "+b);
    
    //    a = b;
    //    b = a; 

    // int temp = a;
    // a = b;
    // b = temp;

//     a = a + b;
//     b = a - b;
//     a = a - b;
//     System.out.println(a+" "+b);
//    } 







 public class SwapTwoNumbers { 
     public static void swap(int a, int b) { 
    a = a + b;
    b = a - b;
    a = a - b;
      System.out.println(a+" "+b+" swap fun"); 
    }
    public static void main(String[] args) {
        int a = 5;
        int b = 10;
        System.out.println(a+" "+b+" main fun");
        swap(a, b); // pass by value
        System.out.println(a+" "+b+" main func");  
    } 
}


// formal parameters wo boxes hote hai jo values recieve kerte hai

// actual parameters values hoti hai
