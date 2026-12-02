package Oops.Generics.GenericInheritance.StudentManagementSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Name : ");
        String name = sc.nextLine();
        System.out.print("ID : ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Course : ");
        String Course = sc.nextLine();
        Student<Integer> student1= new Student<>(id,name,Course);
        student1.displayStudent();
        Student<String> student2= new Student<>("STU202",name,Course);
        student2.displayStudent();
    }
}
