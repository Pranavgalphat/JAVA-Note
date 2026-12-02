package Oops.Generics.GenericInheritance.EmployeeManagementSystem;

public class Manager <T>extends Employee<T>{
    private int teamSize;
    public Manager(T employeeId, String name, double salary,int teamSize) {
        super(employeeId, name, salary);
        this.teamSize=teamSize;
    }
    @Override
    public void displayEmployee(){
        super.displayEmployee();
        System.out.println("Team Size : "+teamSize);
    }
}