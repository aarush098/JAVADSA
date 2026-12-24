package TWODARRAYS;

import java.util.Scanner;

public class RotateMatrix {

  static void printMatrix(int[][] matrix){
        for(int i = 0; i < matrix.length; i++){
        for(int j = 0; j < matrix[i].length; j++){
            System.out.println(matrix[i][j] + " ");
        }
        System.out.println();
        }
    } 

    static int [][] transeposeInPlace(int[][] matrix, int r, int c){
   
    for(int i = 0; i < c; i++){
       for(int j = i; j < r; j++){
        
        int temp = matrix[i][j];
        matrix[i][j] = matrix[j][i];
        matrix[j][i] = temp;
       }  
    }
    return matrix;
  }   

    static void reverseArray(int[] arr){
       int i = 0, j = arr.length-1;
       
       while (i < j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        i++;
        j--;
       }
    }
    
    static void rotate(int[][] matrix, int n){
      // transepose
      transeposeInPlace(matrix, n, n);
      
      // reverse each row of transeposed matrix
      for(int i = 0; i < n; i++){
        reverseArray(matrix[i]);
      }
    }
    
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows and columns of matrix: ");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] matrix = new int[r][c];
        int totalElement = r * c;
        System.out.println("Enter " + totalElement + " values");
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                matrix[i][j] = sc.nextInt();
        }
    }
    System.out.println("Input Matrix");
    printMatrix(matrix);
    
    rotate(matrix, r);
   
   System.out.println("Rotation of matrix");
   printMatrix(matrix);
  }
}
