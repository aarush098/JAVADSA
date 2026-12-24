package LOOPS;

import java.util.Scanner;

public class PrintEvenNumbersOneTo100 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        // for(int i=1; i<=n; i++){
        //     if(i%2 == 0) System.out.println(i);
        // }

        for(int i=1; i<=n; i+=2){
             System.out.println(i);
    }
}
}
