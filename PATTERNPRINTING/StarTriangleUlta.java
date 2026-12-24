package PATTERNPRINTING;

import java.util.Scanner;

public class StarTriangleUlta {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        for(int i=1; i<=n; i++){ // rows
            for(int j=1; j<=n+1-i; j++){ // cols
                System.out.println("*");
                // System.out.println((char)(j+64)+" ");
                // System.out.println(j+" ");
                // System.out.println(i+" ");
            }
            System.out.println();
        } 
    }
}
