package Oops.ExceptionHandling.MethodOverriding._2processData;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Child child = new Child();
        try {
            child.processData();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Program completed");
    }
}
