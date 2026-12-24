package LOOPS;

import java.util.Scanner;

public class PrimeOrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); 
        boolean flag = false; // false means prime number
        for(int i=2; i<n; i++){ // i is a factor of n
            if(n%i==0){
            flag = true; // true means composite    
                break;
            }
        }
        if(n==1)
        System.out.println("Neither prime nor composite");
        else if(flag==false)
        System.out.println("prime number");
        else
        System.out.println("composite Number");
    }
}
