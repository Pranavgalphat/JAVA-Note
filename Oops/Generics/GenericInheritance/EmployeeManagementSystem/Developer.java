package Oops.Generics.GenericInheritance.EmployeeManagementSystem;

public class Developer <T> extends Employee<T> {
    private String programmingLanguage;
   public Developer(T employeeId, String name, double salary,String programmingLanguage) {
        super(employeeId, name, salary);
        this.programmingLanguage=programmingLanguage;
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    @Override
    public void displayEmployee(){
        super.displayEmployee();
        System.out.println("Programming Language "+getProgrammingLanguage());
    }

}
