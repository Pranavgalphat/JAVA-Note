package Oops.Interface.FunctionalInterface.EmployeeSalary;

import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Employee {
    private String name;
    private  double salary;
    private int experience;

    public Employee(String name,double salary,int experience){
        this.name=name;
        this.salary=salary;
        this.experience=experience;
    }
    public String getName(){
        return name;
    }

    public double getSalary(){
        return salary;
    }

    public int getExperience() {
        return experience;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Name       : ");
        String name = sc.nextLine();
        System.out.print("Enter Salary     : ");
        double salary = sc.nextDouble();
        System.out.print("Enter Experience : ");
        int experience = sc.nextInt();
        Employee emp = new Employee(name,salary,experience);

        Predicate<Employee> isExperienced = (employee) -> employee.getExperience() >= 2;
        Predicate<Employee> isHighSalary = (employee) -> employee.getSalary()>=50000;
        Predicate<Employee> isEligible = isExperienced.and(isHighSalary);

        Consumer<String> namePrint = ( Name) ->          System.out.println("Name       : "+Name) ;
        Consumer<Double> salaryPrint = Salary ->        System.out.println("Salary     : "+Salary);
        Consumer<Integer> ExperiencePrint =Experience -> System.out.println("Experience : "+Experience+"(year)");

        Function<Employee,Double> Bonus = (Employee) -> {
            int Experience  =  Employee.getExperience();
            if(Experience < 2) return 0.05* Employee.getSalary();
            else if (Experience >=2 && Experience <=4) return 0.10*Employee.getSalary();
            else return 0.20*Employee.getSalary();
        };

        Function<Employee,Double> FinalSalary = (employee)->{
            double finalSalary  = employee.getSalary()+Bonus.apply(employee);
            return finalSalary;
        };
        Function<Double,String> convert = finalSalary  -> "Final Salary : "+finalSalary;
        Function<Employee,String> combine = FinalSalary.andThen(convert);
        Supplier<String> text =()-> "Salary processing completed!";

        namePrint.accept(name);
        salaryPrint.accept(salary);
        ExperiencePrint.accept(experience);
        System.out.println("Eligible : "+isEligible.test(emp));
        System.out.println("Bonus : "+Bonus.apply(emp));
        System.out.println(combine.apply(emp));
        System.out.println(text.get());
    }
}
