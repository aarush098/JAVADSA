package PATTERNPRINTING;

import java.util.Scanner;

public class ZeroAndOneTriangle {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        for(int i=1; i<=n; i++){ // rows
            for(int j=1; j<=i; j++){ // cols
                // if(i%2!=0){
                //     if(j%2!=0) System.out.println(1+" ");
                //  else System.out.println(0+" ");   
                // }
                // else{
                //     if(j%2==0) System.out.println(1+" ");
                //     else System.out.println(0+" ");
                // }


                
                // if((i%2==1 && j%2==1) || (i%2==0 && j%2==0))
                // System.out.println(1+" ");
                // else System.out.println(0+" ");



                if((i+j)%2==0) System.out.println(1+" ");
                else System.out.println(0+" ");
            }
            System.out.println();
        }   
    }
}
