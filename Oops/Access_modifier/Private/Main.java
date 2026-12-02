package Oops.Access_modifier.Private;

import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("NAME : ");
       String name = sc.nextLine();
       System.out.print("AGE  : ");
       int age = sc.nextInt();

       Student stu = new Student(name,age);
       stu.display();
    }
}
