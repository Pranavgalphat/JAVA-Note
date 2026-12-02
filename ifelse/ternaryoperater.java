package ifelse;

import java.util.Scanner;

public class ternaryoperater {
    static void main(String[] args) {
        System.out.println("ternary operater");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number : ");
        int n = sc.nextInt();
        //condition ? sach : jhoot
        System.out.println((n%2==0) ? "Even" : "Odd");
    }
}
