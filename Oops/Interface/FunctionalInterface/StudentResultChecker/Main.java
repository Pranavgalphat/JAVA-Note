package Oops.Interface.FunctionalInterface.StudentResultChecker;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your marks : ");
        int Marks = sc.nextInt();

        StudentCheck pass = (marks) -> marks>=40;

//        {
//            if(marks >= 40){
//                return true;
//            }
//            else{
//                return false;
//            }
//        };

        StudentCheck Distinction = (marks) -> marks >= 75;
//        {
//            if(marks >= 75){
//                return true;
//            }
//            else{
//                return false;
//            }
//        };

        StudentCheck Even = (marks) -> marks >= 75;
//        {
//            if(marks % 2 == 0) return true;
//            else return false;
//        };

        StudentCheck Valid = (marks) -> marks>=0 && marks<=100;
//        {
//            if(marks>=0 && marks<=100) return true;
//            else return false;
//        };
        System.out.println("Pass/Fail         : "+pass.check(Marks));
        System.out.println("Distinction Marks : "+Distinction.check(Marks));
        System.out.println("Even Marks        : "+Even.check(Marks));
        System.out.println("Valid Marks       : "+Valid.check(Marks));
    }
}
