package RAGHAVJAVA;

import java.util.Scanner;

public class SquareOfItself {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int x = sc.nextInt();
        int square = x * x;
        System.out.print("Square of a number is :" +square);
    }
}
