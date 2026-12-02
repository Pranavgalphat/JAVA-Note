package Oops.Interface.InterfaceVariables;

public class Main {
    public static void main(String[] args) {
        Vehicle v = new Car();
        System.out.println(Vehicle.MAX_SPEED);
        v.start();
    }
}
