package Oops.Generics.GenericInheritance.EmployeeManagementSystem;

public class Employee<T> {
    private T employeeId;
    private String name;
    private double salary;

    public Employee(T employeeId,String name,double salary){
        this.employeeId=employeeId;
        this.name=name;
        this.salary=salary;
    }

    public Employee() {
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public T getEmployeeId() {
        return employeeId;
    }
    public void displayEmployee(){
        System.out.println("EmployeeId : "+getEmployeeId());
        System.out.println("Name : "+getName());
        System.out.println("Salary : "+getSalary());
    }
    public static <T> void displayEmployees(Employee<T> employee){
        System.out.println("Name  : "+employee.getName()+
                        "\nEmployeeId : "+employee.getEmployeeId()+
                "\nSalary : "+employee.getSalary());
    }
}
