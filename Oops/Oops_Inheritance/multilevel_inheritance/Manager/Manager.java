package Oops.Oops_Inheritance.multilevel_inheritance.Manager;

public class Manager extends Employee {
    String department ;

    Manager(String name,int age,double employeeID ,String department){
        super(name ,age ,employeeID);
        this.department=department;
    }

    void display(){
        System.out.println("NAME        : "+name);
        System.out.println("AGE         : "+age);
        System.out.println("EMPLOYEE ID : "+employeeID);
        System.out.println("DEPARTMENT  : "+department);

    }

}
