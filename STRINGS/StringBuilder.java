package STRINGS;

public class StringBuilder {
    public static void main(String[] args) {
    //     java.lang.StringBuilder str=new java.lang.StringBuilder("hello");
    //     str.append("world");
    //     System.out.println(str); // hello
    //     // hello -> mello
    //     str.setCharAt(0,'m'); //set char
    //     System.out.println(str);

    //     str.append(" world"); //append
    //     System.out.println(str); //melloworld

    //     str.insert(2,'y'); //insert
    //     System.out.println(str); //heyllo

    //    str.deleteCharAt(0); // delete 
    //    System.out.println(str); // eylloworld 

    java.lang.StringBuilder sb=new java.lang.StringBuilder("physics");
    System.out.println(sb);
    sb.reverse();
    System.out.println(sb);

    // physics
    sb.delete(2,4); // 2 to 3 delete
    System.out.println(sb);

    System.out.println(sb.substring(3));
    }
}
