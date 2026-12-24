package RECURSION;

public class Power {

    // method 1
    // static int pow(int p, int q){
    //     // base case
    //     if(q == 0) return 1;

    //     // recursive work
    //     int smallAns = pow(p, q-1);

    //     return smallAns * p;
    // }

    // method 2
    static int pow(int p, int q){
        if(q == 0) return 1;
        int smallPow = pow(p, q/2);
        if(q % 2 == 0){ // even
            return smallPow * smallPow;
        } else { // odd // else optional hai lga bhi sakte hai aur nahi bhi
            return p * smallPow * smallPow;
        }
    }
    // time complexity O(logq)
   public static void main(String[] args) {
      System.out.println(pow(5, 4));
   }  
}
