package PATTERNPRINTING;

import java.util.Scanner;

public class AlphanumericTriangle {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        for(int i=1; i<=n; i++){ // rows
            for(int j=1; j<=i; j++){ // cols
                if(i%2!=0) System.out.println(j+" ");
                else System.out.println((char)(j+64)+" ");
            }
            System.out.println();
        }  
    }
}
