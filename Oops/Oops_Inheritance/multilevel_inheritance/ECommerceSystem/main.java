package Oops.Oops_Inheritance.multilevel_inheritance.ECommerceSystem;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter your Name   : ");
        String name = sc.nextLine();
        System.out.print("Enter your userid    : ");
        int userid = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter your Email : ");
        String email = sc.nextLine();
        System.out.print("Enter your Shop Name : ");
        String shopname = sc.nextLine();
        System.out.print("Enter Total Sales     : ");
        double totalSales = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter MembershipLevel : ");
        String membershipLevel = sc.nextLine();
        System.out.print("DiscountRate    : ");
        double discountRate = sc.nextDouble();

        PremiumSeller Ecom = new PremiumSeller(name, userid,email,shopname,totalSales,membershipLevel,discountRate);
        Ecom.display();
    }
}
