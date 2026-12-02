package Oops.Oops_Inheritance.single_inheritance.Employee;

import java.util.Scanner;

public class main {
    static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter your Name   : ");
        String name = sc.nextLine();
        System.out.print("Enter your Age    : ");
        int age = sc.nextInt();
        System.out.print("Enter your EmployeeId : ");
        int employeeId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter your salary : ");
         double salary= sc.nextDouble();

        Employee emp = new Employee(name,age,employeeId, salary);
        emp.Employeedetails();
    }
}