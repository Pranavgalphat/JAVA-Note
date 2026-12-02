package Oops.AbstractClass.Employee;

public class Manager extends Employee {


    public Manager(String name, double salary) {
        super(name, salary);
    }

    @Override
    double calculateBonus() {
        double Bonus = getSalary()*(0.30);
        return Bonus;
    }
    @Override
    void displayDetails(){
        super.displayDetails();
        System.out.println("Manager Bonus : "+calculateBonus());
        System.out.println("Total Salary    : "+ (getSalary()+calculateBonus()));
    }
}
