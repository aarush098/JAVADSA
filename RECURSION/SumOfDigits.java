package RECURSION;

public class SumOfDigits {

    static int sod(int n){
      // method 2
      // base case
      // if(n >= 0 && n <= 9){
      //   return n;
      // }

      // // recursive work - small ans
      // int smallAns = sod(n/10);

      // // self work
      // int ans = smallAns + n%10;

      // return ans;

    //method 2
    if(n >= 0 && n <= 9) return n;
    return sod(n/10) + n%10;
    }
    public static void main(String[] args) {
       System.out.println(sod(12345)); 
    }
}
