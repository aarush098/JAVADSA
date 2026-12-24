package TWODARRAYS;

import java.util.Scanner;

public class MultiDimensionalArray {

    static void printMatrix(int[][] matrix){
        for(int i = 0; i < matrix.length; i++){
        for(int j = 0; j < matrix[i].length; j++){
            System.out.println(matrix[i][j] + " ");
        }
        System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows: ");
        int r = sc.nextInt();
        System.out.println("Enter number of columns: ");
        int c = sc.nextInt();

        int[][] arr = new int[r][c];

        System.out.println("Enter " + r*c + "element");
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        // int[][] arr2 = {
        //                {1, 5, 6},
        //                {7, 9, 11},
        //                {8, 1, 1}
        //                };
        printMatrix(arr);               
    }
}
