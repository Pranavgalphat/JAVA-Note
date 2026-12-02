package Oops.AbstractClass.Employee;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name : ");
        String name = sc.nextLine();
        System.out.print("Salary     : ");
        double salary = sc.nextDouble();
        sc.nextLine();
        Employee emp1 = new Developer(name,salary);
        Employee emp2 = new Manager(name,salary);
        Employee emp3 = new Intern(name,salary);
        emp1.calculateBonus();
        emp1.displayDetails();
        emp2.calculateBonus();
        emp2.displayDetails();
        emp3.calculateBonus();
        emp3.displayDetails();
    }
}