package Oops.Generics.GenericInheritance.EmployeeManagementSystem;

import static Oops.Generics.GenericInheritance.EmployeeManagementSystem.Employee.displayEmployees;

public class Main {
   public static void main(String[] args) {
       Developer<Integer> a = new Developer<>(101, "Pranav", 40000, "Java");
       Developer<String> b = new Developer<>("201", "piyush", 30000, "python");
       Manager<Integer> c = new Manager<>(301, "Prashant", 50000, 5);
       a.displayEmployee();
       System.out.println("---------------------------------");
       b.displayEmployee();
       System.out.println("---------------------------------");
       c.displayEmployee();
       System.out.println("---------------------------------");
       displayEmployees(a);

   }
}
