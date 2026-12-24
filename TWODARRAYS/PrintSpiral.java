package TWODARRAYS;

import java.util.Scanner;

public class PrintSpiral {
    
    static void printMatrix(int[][] matrix){
        for(int i = 0; i < matrix.length; i++){
        for(int j = 0; j < matrix[i].length; j++){
            System.out.println(matrix[i][j] + " ");
        }
        System.out.println();
        }
    }  

    static void printSpiralOrder(int[][] matrix, int r, int c){
        int topRow = 0, bottomRow = r-1, leftcol = 0, rightCol = c-1;
        int totalElements = 0;

        while(totalElements < r * c){
            // topROw -> leftCol to rightCol
            for(int j =leftcol; j <= rightCol && totalElements < r * c; j++){
               System.out.println(matrix[topRow][j]  + " "); 
               totalElements++;
            }
            topRow++;
        }

            // rightCol -> topRow to BottomRow
            for(int i = topRow; i <= bottomRow && totalElements < r * c; i++){
                System.out.println(matrix[i][rightCol] + " ");
                totalElements++;
            }
            rightCol--;

            // bottomRow -> rightCol to leftCol
            for(int j = rightCol; j >= leftcol && totalElements < r * c && totalElements < r * c; j--){
                System.out.println(matrix[bottomRow][j] + " ");
                totalElements++;
            }
            bottomRow--;

            // leftCol -> bottomRow to topRow
            for(int i = bottomRow; i >= topRow && totalElements < r * c; i--){
                System.out.println(matrix[i][leftcol] + " ");
                totalElements++;
            }
            leftcol++;
            System.out.println();
        }
       

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows and columns of matrix: ");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] matrix = new int[r][c];
        int totalElements = r * c;
        System.out.println("Enter " + totalElements + " values: ");
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
            matrix[i][j] = sc.nextInt();
        }
    }
    System.out.println("Input Matrix");
    printMatrix(matrix);
   
   System.out.println("Spiral order");
   printSpiralOrder(matrix, r, c);
  }
}
