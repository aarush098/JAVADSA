package RAGHAVJAVATWO;

import java.util.Scanner;

public class OddEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a number : ");
        int n = sc.nextInt();
        if(n%2==0){
           System.out.print("The number is Even"); 
        }
        else {
            System.out.println("The number is Odd");
        }
    }
}
