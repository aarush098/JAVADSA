package ARRAYS;

public class ReverseArray {
    // public static void print(int[] arr) {
    //  for(int i=0; i<arr.length; i++){
    //     System.out.println(arr[i]+" ");
    //  }   
    //  System.out.println();
    // }
    // public static void swap(int[] arr, int i, int j){
    //    int temp = arr[i];
    //         arr[i] = arr[j];
    //         arr[j] = temp;
    // } 
    // public static void main(String[] args) {
    //     int[] arr = {2, 3, 5, 7, 9, 11, 13, 17};
    //     int n = arr.length;
    //     print(arr);
    //     int i=0, j=n-1;
    //     while(i<j){
    //         swap(arr,i,j);
    //         i++;
    //         j--;
    //     }
    //     print(arr);
    // }



    // mam's pmethods practice

    static int[] reverseArray(int[] arr){
        int n = arr.length;
        int[] ans = new int[n];
        int j = 0;
        //traverse original array in reverse direction 

        //method2

        for(int i= n-1; i>=0; i--){
            ans[j++] = arr[i];
        }


       // method3
        int i = n-1; j=0;
        while(i>=0){
            ans[j++] = arr[i--];
        }


        return ans;
    }


    static void printArray(int[] arr){
        for(int num : arr){
            System.out.println(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int[] ans = reverseArray(arr);
        printArray(ans);
    }
}
