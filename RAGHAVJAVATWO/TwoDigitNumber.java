package RAGHAVJAVATWO;

import java.util.Scanner;

public class TwoDigitNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int n = sc.nextInt();
        if(n>10 && n<100){
            System.out.println("It is a 2 digit number");
        }
        else{
            System.out.println("It is not a 2 digit number");
        }
    }
}
