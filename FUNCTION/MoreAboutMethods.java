package FUNCTION;

public class MoreAboutMethods {
    public static void pehla() {
        doosra();
        for(int i=1; i<=10; i++){
            System.out.println(i+" ");
        }
        System.out.println();
        teesra();
        
    }
    public static void main(String[] args) {
       System.out.println("yo yo");
       pehla();
       System.out.println("gian");
       doosra();
       teesra();
   } 

   public static void teesra() {
    System.out.println("Kaisa hai bro");
    
   }

   public static void doosra() {
    System.out.println("Hi, Good Morning");
    
   }
}
