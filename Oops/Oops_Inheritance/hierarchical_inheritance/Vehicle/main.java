package Oops.Oops_Inheritance.hierarchical_inheritance.Vehicle;

import java.util.Scanner;

public class main {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter Vehicle brand      : ");
       String brand = sc.nextLine();
       System.out.println("Enter Vehicle Speed    : ");
       int Speed = sc.nextInt();
       System.out.println(" Enter NO of dooors    : ");
       int doors= sc.nextInt();
       System.out.println("Enter Vehicle EngineCC : ");
       int engineCC= sc.nextInt();

       Bike bike= new Bike ( brand,Speed,engineCC);
       bike.display();
       Car car= new Car( brand,Speed,doors);
       car.display();

    }
}
