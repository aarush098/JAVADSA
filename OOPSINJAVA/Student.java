package OOPSINJAVA;

public class Student {
    
    public String name;
    private int rno;
    double percent;
    final String schoolName="BBPS";
    static int numberOfStudents;

    //default constructor
    public Student(){
        
    }

    //constructor
    public Student(String name, int rno, double percent){
    //    name=naam;
    //    rno=roll;
    //    percent=per;
         this.name=name;
         this.rno=rno;
         this.percent=percent;
    }

    public int getRno(){ //getter
       return rno; 
    }

    public void setRno(int rno){ // setter
        this.rno=rno;
    }
}
