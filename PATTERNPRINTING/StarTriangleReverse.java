package PATTERNPRINTING;

import java.util.Scanner;

public class StarTriangleReverse {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter n ");
        // int n = sc.nextInt();
        // for(int i=1; i<=n; i++){ // rows
        //     for(int j=1; j<=n; j++){ // cols
        //     if((i+J)>n)   System.out.println("*"+" ");
        //     else System.out.println(" "+" ");
        //     } 
        //     System.out.println();
        // }



        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n ");
        int n = sc.nextInt();
        for(int i=1; i<=n; i++){ // rows
            for(int j=1; j<=n; j++){ // cols
               System.out.println(" "+" " );
            } 
            for(int j=1; j<=i; j++){ // stars
                System.out.println("*"+" ");
            }
            System.out.println();
        }
    }
}
