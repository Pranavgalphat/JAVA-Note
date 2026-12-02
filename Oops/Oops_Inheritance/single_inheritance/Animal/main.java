package Oops.Oops_Inheritance.single_inheritance.Animal;

import java.util.Scanner;

public class main {
   public static void main(String[] args) {
       Scanner sc =new Scanner(System.in);
       System.out.println("-------Animal details-------");
       System.out.print("Enter dog name        : ");
       String name = sc.nextLine();
       System.out.print("Enter the age of dog  : ");
       int age = sc.nextInt();
       sc.nextLine();
       System.out.println("Enter the dog breed : ");
       String breed = sc.nextLine();
       Dog dog = new Dog(name,age,breed);
       dog.AnimalDetails();
    }
}
