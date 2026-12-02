package Oops.Oops_Inheritance.multilevel_inheritance.Manager;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("ENTER NAME         : ");
        String name =sc.nextLine();
        System.out.print("ENTER AGE        : ");
        int age = sc.nextInt();
        System.out.print("ENTER EMPLOYEE ID  : ");
        Double employeeID = sc.nextDouble();
        sc.nextLine();
        System.out.print("ENTER DEPARTMENT   : ");
        String Department = sc.nextLine();
        Manager manag = new Manager(name,age,employeeID,Department);
        manag.display();
    }
}
