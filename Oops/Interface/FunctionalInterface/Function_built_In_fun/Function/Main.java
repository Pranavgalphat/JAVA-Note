package Oops.Interface.FunctionalInterface.Function_built_In_fun.Function;

import java.util.Scanner;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Name : ");
        String name = sc.nextLine();
        Function<String,Integer> length = (text) -> text.length();
        System.out.println("length : "+length.apply(name));
        int NUM =length.apply(name);
        Function<Integer,Integer> square = (Num) -> Num*Num;
        System.out.println("square of letter length : "+square.apply(NUM));
    }
}
