package Oops.Oops_basic;

import java.util.Scanner;

public class _2_prectice {
public static class Employee{
    String name;
    int id;
    double salary;
}

    public static void display(Employee emp) {
        System.out.println(emp.name+" "+emp.id+" "+emp.salary);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee Emp1 = new Employee();
        Emp1.name = "Pranav Galphat";
        Emp1.id =166;
        Emp1.salary=100000;
        display(Emp1);

        Employee Emp2 = new Employee();
        Emp2.name = "kunika bopche";
        Emp2.id =128;
        Emp2.salary=150000;
        display(Emp2);

        Employee Emp3 = new Employee();
        Emp3.name = "piyush pawar";
        Emp3.id =163;
        Emp3.salary= 50000;
        display(Emp3);
        sc.close();
    }
}
