package ifelse;

import java.util.Scanner;

public class nestred {
    static void main(String[] args) {
        System.out.println("Find greatest number of them : ");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number : ");
        int a = sc.nextInt();
        System.out.print("Enter second number : ");
        int b = sc.nextInt();
        System.out.print("Enter third number : ");
        int c = sc.nextInt();
        if (a>b){
            if(a>c){
                System.out.println("grestest number is "+a);
            }else {
                System.out.println("grestest number is "+b);
            }
        }else {
            if(b>c){
                System.out.println("grestest number is "+b);
            }else{
                System.out.println("grestest number is "+c);
            }
        }
    }
}