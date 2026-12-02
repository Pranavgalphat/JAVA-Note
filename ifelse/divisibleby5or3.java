package ifelse;

import java.util.Scanner;

public class divisibleby5or3 {
    static void main(String[] args) {
        System.out.println("find the number divisible by 5 or 3 ");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any value : ");
        int n = sc.nextInt();
        if (n % 3 == 0 || n % 5 == 0) {
            System.out.println("this number divisible by 3 or 5 ");
        } else {
            System.out.println("this number is not divisible by 3 or 5 ");
        }
    }
}
