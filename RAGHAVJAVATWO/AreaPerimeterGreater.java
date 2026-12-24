package RAGHAVJAVATWO;

import java.util.Scanner;

public class AreaPerimeterGreater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length : ");
        int length = sc.nextInt();
        System.out.println("Enter breadth : ");
        int breadth = sc.nextInt();
        int area = length*breadth;
        int perimeter = 2 * (length + breadth);
        if(area>perimeter){
            System.out.println("Area is greater than perimeter");
        } 
        else if(perimeter>area) {
            System.out.println("perimeter is greater than area");
        }
        else{
            System.out.println("Area and perimeter are equal"); 
        }
    }
}
