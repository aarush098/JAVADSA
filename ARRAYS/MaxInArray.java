package ARRAYS;

public class MaxInArray {
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 4, 9, 12, 6, 78, 34, 23, 9};
        // int max = arr[0];
        int max = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>max) max = arr[i];
        }
        System.out.println(max);
    }
}
