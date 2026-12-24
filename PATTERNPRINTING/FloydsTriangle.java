package PATTERNPRINTING;

import java.util.Scanner;

public class FloydsTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        int a = 1;
        for(int i=1; i<=n; i++){ // rows
            for(int j=1; j<=i; j++){ // cols
                System.out.println(a+" ");
                if(a<10) System.out.println(" ");
                a++;
            }
            System.out.println();
        }
    }
}
