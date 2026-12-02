package Oops.Interface.FunctionalInterface.Predicate_built_In_fun;

import java.util.Scanner;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Mark : ");
        int Marks = sc.nextInt();
        Predicate<Integer> pass = marks -> marks >= 40;
        Predicate<Integer>  Distinction = marks -> marks >= 75;
        Predicate<Integer>  Even= marks -> marks %2==0;
        Predicate<Integer> Vaild = marks -> marks>=0 && marks <=100;
        Predicate<Integer> eligible = pass.and(Vaild);
        Predicate<Integer> goodstudent = Distinction.or(Even);
        Predicate<Integer> fail = pass.negate();
        System.out.println("Pass        : "+pass.test(Marks));
        System.out.println("Distinction : "+Distinction.test(Marks));
        System.out.println("Even Marks  : "+Even.test(Marks));
        System.out.println("Vaild Marks : "+Vaild.test(Marks));
        System.out.println("Eligible    : "+eligible.test(Marks));
        System.out.println("Goodstudent : "+goodstudent.test(Marks));
        System.out.println("Fail        : "+fail.test(Marks));
    }
}
