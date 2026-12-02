package Oops.Interface.FunctionalInterface.Consumer_built_In_fun;

import java.util.Scanner;
import java.util.function.Consumer;

public class Main {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter Your Name : ");
        String Name = sc.nextLine();

       Consumer<String> printName = name -> System.out.println("STUDENT NAME : "+name);
       Consumer<String> upperCase = name -> System.out.println("UPPER CASE   : "+name.toUpperCase());
       Consumer<String> Namelength = name -> System.out.println("Name Length : "+name.length());
       printName.accept(Name);
       upperCase.accept(Name);
       Namelength.accept(Name);
    }
}
