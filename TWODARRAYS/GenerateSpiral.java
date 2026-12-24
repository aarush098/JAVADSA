package TWODARRAYS;

import java.util.Scanner;

public class GenerateSpiral {
   
    static void printMatrix(int[][] matrix){
        for(int i = 0; i < matrix.length; i++){
        for(int j = 0; j < matrix[i].length; j++){
            System.out.println(matrix[i][j] + " ");
        }
        System.out.println();
        }
    }  

    static int[][] generateSpiralMatrix(int n){
        int[][] matrix = new int[n][n];

        int topRow = 0, bottomRow = n-1, leftcol = 0, rightCol = n-1;
        int curr = 1;

        while(curr <= n * n){
            // topROw -> leftCol to rightCol
            for(int j =leftcol; j <= rightCol && curr < n * n; j++){
            matrix[topRow][j] = curr++;  
            }
            topRow++;

            // rightCol -> topRow to BottomRow
            for(int i = topRow; i <= bottomRow && curr < n * n; i++){
                matrix[i][rightCol] = curr++;
            }
            rightCol--;

            // bottomRow -> rightCol to leftCol
            for(int j = rightCol; j >= leftcol && curr < n * n; j--){
                matrix[bottomRow][j] = curr++;
            }
            bottomRow--;

            // leftCol -> bottomRow to topRow
            for(int i = bottomRow; i >= topRow && curr < n * n; i--){
                matrix[i][leftcol] = curr++;
            }
            leftcol++;
        }
        return matrix;
    }
       

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();

        int[][] matrix = generateSpiralMatrix(n);
        printMatrix(matrix);    
    }
}