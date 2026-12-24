package FUNCTION;

public class PassingArgument {
    // public static void greet(String name) {
    //     System.out.println("Good Morning "+name);
    // }
    // public static void main(String[] args) { 
    //     greet("Aarush yadav");
    // }


    // public static void main(String[] args) {
    //    sum(70, -17, 45);
    // }
    // public static void sum(int a, int b, int c) {
    //     System.out.println("Sum is "+(a+b+c));
    // }

    public static void main(String[] args) {
       intro("Rahul",35);
       intro("preeti",27);
       // intro(20, "Deepak"); Galat
        }
     public static void intro(String name, int age) {
         System.out.println("Hello "+name+" your age is "+age);
     }
}