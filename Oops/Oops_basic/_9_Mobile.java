package Oops.Oops_basic;

import java.util.Scanner;

public class _9_Mobile {

    static class Mobile{
        String brand;
        int price;
        int ram;
        int mah ;
        Mobile(String brand,int price,int ram ,int mah){
            this.brand=brand;
            this.price=price;
            this.ram=ram;
            this.mah= mah;
        }
        void display(){
            System.out.println("---- Mobile Details ----");
            System.out.println("Brand      : " + brand);
            System.out.println("Price      : " + price + " Rs");
            System.out.println("RAM        : " + ram + " GB");
            System.out.println("Battery    : " + mah + " mAh");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Brand: ");
        String brand = sc.nextLine();

        System.out.print("Enter Price: ");
        int price = sc.nextInt();

        System.out.print("Enter RAM (GB): ");
        int ram = sc.nextInt();

        System.out.print("Enter Battery (mAh): ");
        int mah = sc.nextInt();

        Mobile mob = new Mobile(brand,price,ram,mah);
        mob.display();
        sc.close();
    }
}
