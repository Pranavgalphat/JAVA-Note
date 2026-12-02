package Oops.Oops_Inheritance.single_inheritance.Student;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter your Name   : ");
        String name = sc.nextLine();
        System.out.print("Enter your Age    : ");
        int age = sc.nextInt();
        System.out.print("Enter your Rollno : ");
        double rollno = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter your Branch : ");
        String branch = sc.nextLine();

        Student Stu = new Student(name,age,rollno,branch);
        Stu.studentdetails();
    }
}
