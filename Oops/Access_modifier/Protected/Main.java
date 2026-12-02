package Oops.Access_modifier.Protected;

import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter Vehicle speed : ");
       int speed = sc.nextInt();
       Car car = new Car();
       car.speed = speed;
       car.display();
    }
}
