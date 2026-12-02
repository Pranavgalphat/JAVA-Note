package Oops.ExceptionHandling.MethodOverriding._1MethodOverriding;

import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) {
        Child child = new Child();
        try {
            child.readFile();
        }catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Program completed");
    }
}
