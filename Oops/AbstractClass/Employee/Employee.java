package Oops.AbstractClass.Employee;

public abstract class Employee {
    private String name;
    private double salary;

    public Employee(String name,double salary){
        this.name = name;
        this.salary = salary;
    }
   protected double getSalary(){
        return salary;
   }
    protected String getName (){
        return name;
    }
    abstract double calculateBonus();
    void displayDetails(){
        System.out.println("NAME    : "+getName());
        System.out.println("Salary  : "+getSalary());
    }
}
