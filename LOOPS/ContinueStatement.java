package LOOPS;

public class ContinueStatement {
    public static void main(String[] args) {
       // 2 3 4 6 8 9.....
    //    for(int i=1; i<=100; i++){
    //     if(i%2==0 || i%3==0)
    //     if(i==14 || i==27) continue;
    //     System.out.println(i);
    //    } 

    for(int i=1; i<=100; i++){
        System.out.println("Hello World");
         if(i%2==1) continue;
        System.out.println(i);   
    }
    }
}
