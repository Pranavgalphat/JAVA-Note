package Oops.Oops_basic;

//public class _5_DefaultConstractor {
//   public static class Student {
//       String name;
//       int rollNo;
//       double cgpa;
//
//       Student() { // default constractor
//           this.name = "pranav";
//           this.rollNo = 166;
//           this.cgpa = 7.99;
//       }
//       void display() {
//           System.out.println("Name    : " + name);
//           System.out.println("Roll No : " + rollNo);
//           System.out.println("CGPA    : " + cgpa);
//       }
//   }
//    public static void main(String[] args) {
//       Student s = new Student();
//       s.display();
//    }
//}

//2 Create an Employee class with:
public class _5_DefaultConstractor {
   public static class Employee{
        String name;
        int id;
        int salary;
        Employee(){
            this.name="Pranav Galphat";
            this.id =166;
            this.salary =50000;
        }
        void display() {
           System.out.println("Name   : " + name);
           System.out.println("id     : " + id);
           System.out.println("Salary : " + salary);
       }
    }
   public static void main(String[] args) {
        Employee Emp1 = new Employee();
        Emp1.display();
    }
}