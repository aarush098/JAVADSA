package SORTING;

public class RadixSort {

    static int findMax(int[] arr){
        int mx=Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>mx){
               mx=arr[i];
            }
        }
        return mx;
    }
    static void countSort(int[] arr, int place){
    int n=arr.length;
    int[] output=new int[n]; 
    int[] count=new int[10];
    for(int i=0; i<arr.length; i++){// store the count of each element
        count[(arr[i]/place)%10]++;
    }
    for(int i=1; i<count.length; i++){ // prefix sum
       count[i]+=count[i-1];
    }
    // find the index of each element of the original arr in count arr, and place the elements in output arr
    for(int i=n-1; i>=0; i--){
        int idx=count[(arr[i]/place)%10]-1;
        output[idx]=arr[i];
        count[(arr[i]/place)%10]--;
    }
    for(int i=0; i<n; i++){
        arr[i]=output[i];
    }
}
static void radixSort(int[] arr){
    // get maximum element
    int max=findMax(arr);
    // apply counting sort to sort elements based on place value
    for(int place=1; max/place>0; place*=10){
        countSort(arr, place);
    }
}
    public static void main(String[] args) {
       int[] arr={43,453,626,894,0,3};
       radixSort(arr);
       for(int val:arr){
        System.out.println(val+" ");
       }
       System.out.println();
    }
}