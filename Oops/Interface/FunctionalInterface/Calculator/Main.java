package Oops.Interface.FunctionalInterface.Calculator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first  : ");
        int a = sc.nextInt();
        System.out.print("Enter second : ");
        int b = sc.nextInt();

        Calculator addition = new Calculator() {
            @Override
            public int calculate(int a, int b) {
                return a+b;
            }
        };


//        Calculator addition = (x, y) -> x + y; //  this both are same thing
//
        Calculator subtraction = (x, y) -> x - y;

        Calculator multiplication = (x, y) -> x * y;

        Calculator division = (x, y) -> x / y;

        System.out.println("Addition       : " + addition.calculate(a, b));
        System.out.println("Subtraction    : " + subtraction.calculate(a, b));
        System.out.println("Multiplication : " + multiplication.calculate(a, b));
        System.out.println("Division       : " + division.calculate(a, b));
    }
}
