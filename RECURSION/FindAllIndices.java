package RECURSION;

import java.util.ArrayList;

public class FindAllIndices {

//     static void findAllIndices(int[] a, int n, int target, int idx){
        
//         //base case
//         if(idx >= n){
//             return;
//         }

//         //self work
//         if(a[idx]==target){
//             System.out.println(idx);
//         }

//         //recursive work
//         findAllIndices(a, n, target, idx+1); // 1, 3, 4 print by recursion 
//     }
//     public static void main(String[] args) {
//         int[] a = {1, 2, 4, 4, 4, 5, 6};
//         int target = 4;
//         int n = a.length;
//         findAllIndices(a, n, target, 0);
//     }







// arr - 4, 4, 3, 4
// target - 4
// ans(arrayList) - {0, 1, 3}
  static ArrayList<Integer>allIndices(int[] a, int n, int target, int idx){
     //base case
     if(idx >= n){
        return  new ArrayList<>();
        // return new ArrayList<Integer>(); // return empty arrayList
     }
        ArrayList<Integer> ans = new ArrayList<>();

        //self work
        if(a[idx]==target){ // ans - {0}
            ans.add(0,idx);
        }

        //recursive work 
        ArrayList<Integer> smallAns = allIndices(a, n, target, idx+1); // smallAns = {1, 3}
        ans.addAll(smallAns); // {0, 1, 3}

        return ans;
     }

  public static void main(String[] args) {
    int[] a = {1, 2, 4, 4, 5, 4};
    int target = 4;
    int n = a.length;
    ArrayList<Integer> ans = allIndices(a, n, target, 0);
    for(Integer i:ans){
        System.out.println(i);
    }
  }
}
