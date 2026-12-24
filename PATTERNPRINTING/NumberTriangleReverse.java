package PATTERNPRINTING;

import java.util.Scanner;

public class NumberTriangleReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n ");
        int n = sc.nextInt();
        for(int i=1; i<=n; i++){ // lines
            for(int j=1; j<=n; j++){ // spaces
               System.out.println(" "+" ");
            } 
            for(int j=1; j<=i; j++){ // stars
                System.out.println((char)(j+64)+" ");
            }
            System.out.println();
        }
    }
}
