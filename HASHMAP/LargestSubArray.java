package HASHMAP;
import java.util.HashMap;

public class LargestSubArray {
    int zeroSumLargestSubarray(int[] arr, int n){
       HashMap<Integer, Integer> mp=new HashMap<>();
       // esme prefixsum, index store kara rhe hain
       int maxLen=0, prefSum=0;
       mp.put(0, -1);
       for(int i=0; i<arr.length; i++){
        prefSum+=arr[i];
        if(mp.containsKey(prefSum)){
           maxLen=Math.max(maxLen, i-mp.get(prefSum)); 
        }else{
            mp.put(prefSum, i);
        }
       }
       return maxLen;
    }
}

// TIME COMPLEXITY = O(logn)
