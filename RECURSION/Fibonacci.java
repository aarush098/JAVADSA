package RECURSION;

public class Fibonacci {

    static int fib(int n){
        // base case
        if(n == 0 || n == 1){
            return n;
        }

        // method 1
        // // subproblems - recursive work
        // int prev = fib(n-1);
        // int prevprev = fib(n-2);

        // // self work
        // return prev + prevprev;  

        // method 2
        return fib(n-1) + fib(n-2);
    }
    public static void main(String[] args) {


        // method 2
        for(int i = 0; i <= 10; i++){
            System.out.println(fib(i));
        }

        //method 1
        // System.out.println(fib(7));
    }
}
