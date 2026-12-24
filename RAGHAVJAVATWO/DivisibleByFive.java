package RAGHAVJAVATWO;

import java.util.Scanner;

public class DivisibleByFive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number :");
        int n = sc.nextInt();
        if(n%5 == 0){
            System.out.println("The number is divisible by five");
            System.out.println("Good Morning");
        }
        else {
            System.out.println("The number is not divisible by five");
            System.out.println("Good Evening");
        }
    }
}
 