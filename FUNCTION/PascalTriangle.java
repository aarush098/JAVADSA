package FUNCTION;

import java.util.Scanner;

public class PascalTriangle {
    public static int fact(int x) {
      int xFact = 1;
      for(int i=1; i<=x; i++){
      xFact *= i;   
    }
    return xFact;
}
    public static void main(String[] args) {
      Scanner Sc=new Scanner(System.in);
      int n = Sc.nextInt();
      for(int i=0; i<=n; i++){
        for(int j=0; j<=i; j++){ //spaces
            System.out.println(" "+" ");
        }
        for(int j=0; j<=i; j++){
            int icj = fact(i)/(fact(j)*fact(i-j));
            System.out.println(icj+" "+" "+" ");
        }
        System.out.println();
      }  
    }
}
