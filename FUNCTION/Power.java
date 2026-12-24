package FUNCTION;

import java.util.Scanner;

public class Power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // int pow = 1;
        // for(int i=1; i<=b; i++){
        //     pow *= a;
        // }
        // System.out.println(pow);
         
        // METHODS


        System.out.println(Math.pow(4,3));
        System.out.println(Math.sqrt(16));
        System.out.println(Math.cbrt(3.1415));
        System.out.println(Math.abs(-6));
        System.out.println(Math.floor(-3.14));
        System.out.println(Math.max(4,8));
        System.out.println(Math.min(4,3));
        
        int a = 5, b = 8, c = 2;
        System.out.println(Math.max(a,Math.max(b,c)));
    }
}
