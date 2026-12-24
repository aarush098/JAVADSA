package RAGHAVJAVATWO;

import java.util.Scanner;

public class Graph {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter x coordinate : ");
        int x = sc.nextInt();
        System.out.println("Enter y coordinate : ");
        int y = sc.nextInt();
        if(x==0 && y==0){
            System.out.println("The point is origin");
        }
        else if(x==0){
              System.out.println("The point is on y axis");
        }
        else if(y==0){
            System.out.println("The point is on x axis");
        }
        else{
            System.out.println("conditon not matched");
        }
    }
}
