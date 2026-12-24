package FUNCTION;

// public class Scope {
//     public static void main(String[] args) {
//     int i;
//     for(i=1; i<=8; i++){
//         System.out.println(i+" ");
//     }     
//     System.out.println("*"+i+"*");
//     }
//     public static void fun() {
//         System.out.println(i);
        
//     }



// public class Scope {
//     static int i;
//     public static void main(String[] args) {
//     i=16;
//     System.out.println(i);
//     fun();
//     System.out.println(i);
//     }
//     public static void fun() {
//     i = 20;    
//     }




public class Scope {
    static int i;
    public static void main(String[] args) {
    i=16;
    System.out.println(i);
    int i = 23;
    System.out.println(i);
    fun();
    }
    public static void fun() {
        System.out.println(i);
    int i = 70;   
    System.out.println(i); 
    }
}
