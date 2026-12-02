package Oops.Interface.NestedInterfaces.Vehicle;

public class Main {
    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle.Engine engine = new Car();
        car.start();
        engine.run();
    }
}
