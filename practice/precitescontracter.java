package practice;

import java.util.Scanner;

public class precitescontracter {
public static class Employee{
    int id ;
    String name ;
    double salary ;
    Employee(int id ,String name, double salary){
        this.id = id ;
        this.name = name ;
        this.salary= salary;
    }
    void display(){
        System.out.println("---Employee Detail---");
        System.out.println("Employee id     = "+id);
        System.out.println("Employee name   ="+name);
        System.out.println("Employee salary = "+salary);
    }
}
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Employee id     = ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Employee name   = ");
        String name = sc.nextLine();
        System.out.print("Employee salary = ");
        double salary = sc.nextDouble();
        Employee emp = new Employee(id,name,salary);
        emp.display();
    }
}