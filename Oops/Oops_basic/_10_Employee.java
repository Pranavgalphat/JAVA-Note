package Oops.Oops_basic;

import java.util.Scanner;

public class _10_Employee {
    static class Employee{
        int id;
        String name;
        double salary;
        Employee(){
        }
        Employee(int id, String name){
            this.id=id;
            this.name=name;
        }
        Employee(int id, String name, double salary){
            this.id=id;
            this.name=name;
            this.salary=salary;
        }
        void display(){
            System.out.println("---Employee Detail---");
            System.out.println("Employee id     = "+id);
            System.out.println("Employee name   ="+name);
            System.out.println("Employee salary = "+salary);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Employee id : ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Employee name : ");
        String name = sc.nextLine();

        System.out.print("Employee salary : ");
        double salary = sc.nextDouble();

        Employee emp = new Employee();
        Employee emp1 = new Employee(id,name);
        Employee emp2 = new Employee(id,name,salary);
        emp.display();
        emp1.display();
        emp2.display();
    }
}
