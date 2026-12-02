package Oops.AbstractClass.Employee;

public class Developer extends Employee{

    public Developer(String name, double salary) {
        super(name, salary);
    }

    @Override
    double calculateBonus() {
        double Bonus = getSalary()*(0.20);
        return Bonus;
    }
    @Override
    void displayDetails(){
        super.displayDetails();
        System.out.println("Developer Bonus : "+calculateBonus());
        System.out.println("Total Salary    : "+ (getSalary()+calculateBonus()));
    }
}
