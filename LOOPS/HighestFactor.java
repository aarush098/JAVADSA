package LOOPS;

import java.util.Scanner;

public class HighestFactor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        int hf = 1;
        for(int i=n-1; i>=11; i--){
            if(n%i==0)  // i is a factor of n
            System.out.println(i);
            hf = 1;
            break;
            }
        System.out.println(hf);
    }
}
