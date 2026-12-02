package Oops.Access_modifier.Default;

import java.util.Scanner;

public class main {
   public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
      System.out.print("NAME : ");
      String name = sc.nextLine();
        System.out.print("ID : ");
        int id = sc.nextInt();
        Employee emp = new Employee();
        emp.name=name;
        emp.id=id;
   }
}
