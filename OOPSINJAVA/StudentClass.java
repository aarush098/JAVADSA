package OOPSINJAVA;
import java.util.Scanner;

public class StudentClass {
    // creating a new data type
    // public static class Student{
    //    String name;
    //    int rno;
    //    double percent;
    // }
    // public static void fun(Student x){
    //   System.out.println(x.name);
    //   return;
    // }
    // public static void change(Student s){
    //   s.name="Raghav";
    // }
    // public static void main(String[] args) {


      //  Student s1=new Student(); // declaration
      //  s1.name="Aarush";
      //  s1.rno=76;
      //  s1.percent=75;
      //  System.out.println(s1.getRno());
      //   s1.setRno(76);

      //constructor
      public static void main(String[] args) {
      // Student s1=new Student("Raghav", 76, 92.1);
      // System.out.println(s1.name);
      // System.out.println(s1.rno);
      // System.out.println(s1.percent);

      //final keyword
      // Student s1=new Student();
      // s1.percent=88.6;
      // s1.name="raghav";
      // s1.rno=76;
      // //s1.nameName="DPS";
      // System.out.println(s1.schoolName);

      // Student s2=new Student("rahul", 67, 98.3);
      // System.out.println(s2.schoolName);


      // static keyword
      Student s1=new Student("raghav", 76, 88.6);
      System.out.println(s1.numberOfStudents);
      Student s2=new Student("rahul", 67, 82.6);
      System.out.println(s2.numberOfStudents);
      Student s3=new Student("rohan", 66, 85.6);
      System.out.println(s3.numberOfStudents);
    }
}
