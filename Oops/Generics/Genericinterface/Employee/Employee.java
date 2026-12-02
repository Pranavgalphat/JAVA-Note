package Oops.Generics.Genericinterface.Employee;

public class Employee {
   String name;
   int id;
    double salary;
    Employee(String name,int id,double salary){
        this.name=name;
        this.id=id;
        this.salary=salary;
    }
    @Override
    public String toString() {
        return "Name: " + name +
                "\nID : " + id +
                "\nSalary: " + salary;
    }
}
