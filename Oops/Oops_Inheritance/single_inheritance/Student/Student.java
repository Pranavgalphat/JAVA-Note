package Oops.Oops_Inheritance.single_inheritance.Student;

public class Student extends person{
    double rollno ;
    String branch;

    Student (String name, int age, double rollno, String branch){
        super(name, age);
        this.rollno = rollno;
        this.branch = branch;
    }

    void studentdetails(){
        System.out.println("--------Student Details-------");
        System.out.println("Name   : "+name);
        System.out.println("Age    : "+age);
        System.out.println("RollNo : "+rollno);
        System.out.println("Branch : "+branch);
    }
}
