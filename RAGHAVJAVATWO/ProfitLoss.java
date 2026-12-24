package RAGHAVJAVATWO;

import java.util.Scanner;

public class ProfitLoss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter cost price : ");
        int cp = sc.nextInt();
        System.out.println("Enter selling price : ");
        int sp = sc.nextInt();
        if(sp>cp){
            System.out.println("your profit is : ");
            int profit = sp - cp;
            System.out.println(profit); 
        }
        else {
            System.out.println("your loss is : ");
            int loss = cp - sp;
            System.out.println(loss);
        }
    }
}
// if cost price and selling price of an item is input through the keyboard, write a program to determine whether the seller has made profit or incurred loss. Also determine how much profit he made or loss he incurred.