package RAGHAVJAVATWO;

import java.util.Scanner;

public class NestedThreeAndFive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    System.out.println("Enter a Number : ");
    int n = sc.nextInt();
    if(n%5==0){
        if(n%3==0){
            System.out.println("the no. is divisible by 3 and 5");
        }
        else{
            System.out.println("Not divisible");
        }
    }
    else{
        System.out.println("Not divisible"); 
      }
   }
}
