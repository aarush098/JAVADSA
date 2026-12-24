package PATTERNPRINTING;

import java.util.Scanner;

public class StarPyramid {
    public static void main(String[] args) {
    //    Scanner sc = new Scanner(System.in);
    //     System.out.println("Enter n ");
    //     int n = sc.nextInt();
    //     for(int i=1; i<=n; i++){ // rows
    //         for(int j=1; j<=n-i; j++){ // spaces
    //            System.out.println(" "+" " );
    //         } 
    //         for(int j=1; j<=2*i-1; j++){ // stars
    //             System.out.println("*"+" ");
    //         }
    //         System.out.println();
    //     } 
    
    


    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter n ");
    // int n = sc.nextInt();
    // int nsp = n-1, nst = 1;
    // for(int i=1; i<=n; i++){ // rows
    //     for(int j=1; j<=nsp; j++){ // spaces
    //        System.out.println(" "+" " );
    //     } 
    //     for(int j=1; j<=nst; j++){ // stars
    //         System.out.println("*"+" ");
    //     }
    //     nsp--;
    //     nst += 2;
    //     System.out.println();
    // }  




    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n ");
    int n = sc.nextInt();
    int nsp = 0, nst = n;
    for(int i=1; i<=n; i++){ // rows
        for(int j=1; j<=nsp; j++){ // spaces
           System.out.println(" "+" " );
        } 
        for(int j=1; j<=nst; j++){ // stars
            System.out.println("*"+" ");
        }
        nsp++;
        nst --;
        System.out.println();
       }
    }
}