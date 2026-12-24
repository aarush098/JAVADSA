package ARRAYS;

public class InitialisationOfArrays {
    public static void main(String[] args) {
    //  int[] arr = {76, 88, 13, 82, 83};
    //  int x = 10;
    //  System.out.println(arr[0]);
    //  System.out.println(arr[1]);
    //  System.out.println(arr[2]);
    //  System.out.println(arr[3]); 
    //  System.out.println(arr[4]);  


    //methods 2
    // System.out.println(arr[3]);
    // arr[3] = 55;
    // System.out.println(arr[3]);
    // System.out.println(arr[0]);


    // methods 3
    // int[] arr = new int[7];
    // arr[0] = 10;
    // arr[1] = 20;
    // arr[2] = 30;
    // arr[3] = 40;
    // arr[4] = 50;
    // arr[5] = 60;
    // arr[6] = 70;
    // System.out.println(arr[4]);


    int[] arr = {76, 88, 13, 82, 83, 45, 46, 48, 23, 34,};
    // System.out.println(arr.length);  // arr.length array ki size ko btata hai ki length kitni badi hai


    
     int n = arr.length;
    for(int i=0; i<=n; i++){
        System.out.println(arr[i]+" ");
    }
  }
}
