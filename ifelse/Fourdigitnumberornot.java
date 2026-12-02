package ifelse;

import java.util.Scanner;

public class Fourdigitnumberornot {
    public static void main (String[] args){
        System.out.println("check the number four digit or not ");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number : ");
        double n = sc.nextDouble();
        if (n>999 && n<=9999){
            System.out.println("number is four digit number ");
        }else {
            System.out.println("number is not four digit number ");
        }
    }
}
