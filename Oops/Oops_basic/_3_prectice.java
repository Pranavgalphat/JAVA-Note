package Oops.Oops_basic;

import java.util.Scanner;

public class _3_prectice {
    public static class Mobile{
        String brand ;
        String model ;
        int storage;
        int battery;
    }

    static void display(Mobile mob) {
        System.out.println("Mobile Brand = "+mob.brand);
        System.out.println("Mobile Model = "+mob.model);
        System.out.println("Mobile storage = "+mob.storage);
        System.out.println("Mobile battery = "+mob.battery);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Mobile Mob1 = new Mobile();
        System.out.print("Enter your Mobile Brand : ");
        Mob1.brand =sc.nextLine();
        System.out.print("Enter your Mobile Model : ");
        Mob1.model= sc.nextLine();
        System.out.print("Enter Storage of your Mobile : ");
        Mob1.storage = sc.nextInt();
        System.out.print("Enter your Mobile battery capacity : ");
        Mob1.battery = sc.nextInt();
        display(Mob1);
        sc.close();
    }
}
