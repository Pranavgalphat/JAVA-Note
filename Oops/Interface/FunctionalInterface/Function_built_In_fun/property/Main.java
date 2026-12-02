package Oops.Interface.FunctionalInterface.Function_built_In_fun.property;

import java.util.Scanner;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int num = sc.nextInt();
        Function<Integer,Integer> doubleNumber = (Num) -> Num*2;
        Function<Integer,Integer> square = (Num) -> Num*Num;
        System.out.println("DoubleNumber   : "+doubleNumber.apply(num));
        System.out.println("Square         : "+square.apply(num));

        Function<Integer,Integer> andThen = doubleNumber.andThen(square);
        Function<Integer,Integer> compose = doubleNumber.compose(square);
        System.out.println("andThen result : "+ andThen.apply(num));
        System.out.println("compose        : "+ compose.apply(num));
    }
}

