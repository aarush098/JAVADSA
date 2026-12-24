package ARRAYS;

public class PassingArrayToMethods {
    // public static void change(int[] aarush) {
    //     aarush[1] = 54;
    // }
    // public static void main(String[] args) {
    //    int[] arr = {12, 23, 34, 45}; 
    //    System.out.println(arr[1]);
    //    change(arr);
    //    System.out.println(arr[1]); 
    //}

    public static void swap(int[] a) {
        int temp = a[0];
        a[0] = a[1];
        a[1] = temp;
    }
    public static void main(String[] args) {
        int[] a = {10, 20};
        System.out.println(a[0]+" "+a[1]);
        swap(a);
        System.out.println(a[0]+" "+a[1]);
    }
}
