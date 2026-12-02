package Oops.Oops_Inheritance.multilevel_inheritance.Manager;

public class Employee extends Person{
    double employeeID;
    Employee(String name ,int age ,double employeeID){
        super(name,age);
        this.employeeID = employeeID;
    }
}