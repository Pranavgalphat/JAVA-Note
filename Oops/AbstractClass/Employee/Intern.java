package Oops.AbstractClass.Employee;

public class Intern extends Employee {

    public Intern(String name, double salary) {
        super(name, salary);
    }
    @Override
    double calculateBonus() {
        double Bonus = getSalary() * (0.10);
        return Bonus;
    }
    @Override
    void displayDetails(){
        super.displayDetails();
        System.out.println("Intern Bonus : "+calculateBonus());
        System.out.println("Total Salary    : "+ (getSalary()+calculateBonus()));
    }
}