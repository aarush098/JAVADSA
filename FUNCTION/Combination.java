// package FUNCTION;

// import java.util.Scanner;

// public class Combination {
//     public static void main(String[] args) {
//       Scanner sc = new Scanner(System.in);
//       int n = sc.nextInt();
//       int r = sc.nextInt();
//       int nFact = 1;
//       for(int i=1; i<=n; i++){
//       nFact *= i;  
//     }
//     int rFact = 1;
//     for(int i=1; i<=r; i++){
//         rFact *= i;
//     }
//     int n_rFact = 1;
//     for(int i=1; i<=n-r; i++){
//         n_rFact *= i;
//     }
//     int ncr = nFact/(rFact*n_rFact);
//     System.out.println(ncr);
//   }
// }



//method 2

package FUNCTION;

import java.util.Scanner;

public class Combination { 
    public static int fact(int x) {
        int xFact = 1;
      for(int i=1; i<=x; i++){
      xFact *= i;   
    }
    return xFact;
}
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int r = sc.nextInt();
      
    int ncr = fact(n)/(fact(r) * fact(n-r));
    int npr = fact(n)/(fact(n-r));
    System.out.println(ncr);
  }
}
