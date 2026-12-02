package Oops.Oops_Inheritance.single_inheritance.Employee;

public class Employee extends Person{
    int employeeId;
    double salary;
    Employee(String name, int age, int employeeId, double salary){
        super(name,age);
        this.employeeId=employeeId;
        this.salary=salary;
    }
    void Employeedetails(){
        System.out.println("--------Student Details-------");
        System.out.println("Name   : "+name);
        System.out.println("Age    : "+age);
        System.out.println("Employee : "+employeeId);
        System.out.println("Salary: "+salary);
    }
}
