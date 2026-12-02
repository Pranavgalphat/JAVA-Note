package Oops.Interface.FunctionalInterface.Supplier;

import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        Supplier<String> message = () -> "Welcome to Java...";
        System.out.println(message.get());
    }
}
