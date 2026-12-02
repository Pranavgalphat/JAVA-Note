package Oops.Generics.Genericinterface.Student;

public class Student  {
    String name;
    int rollNumber;
    double cgpa;
    Student(String name,int rollNumber,double cgpa){
        this.name= name;
        this.rollNumber=rollNumber;
        this.cgpa=cgpa;
    }
    @Override
    public String toString() {
        return "Name: " + name +
                "\nRoll Number: " + rollNumber +
                "\nCGPA: " + cgpa;
    }
}
