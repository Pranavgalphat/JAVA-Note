package Oops.Interface.FunctionalInterface.Function_built_In_fun.FunctionChaining;

import java.util.Scanner;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Name : ");
        String name = sc.nextLine();
        Function<String, Integer> length = (text) -> text.length();
        Function<Integer,String> convert = (Num) -> ("Length is : "+Num);
        Function<String,String> result = length.andThen(convert);
        System.out.println( result.apply(name));
    }
}
