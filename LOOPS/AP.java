package LOOPS;

import java.util.Scanner;

public class AP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        // 4 7 10 13 16....
        // for(int i=1; i<=2*n-1; i+=2){
        //     System.out.println(i+" ");
        // }

        // 4 7 10 13 16....\
        int a = 3, d = 4;
        for(int i=1; i<=n; i++){
            System.out.println(a+" ");
            a += d;
        }
    }
}
