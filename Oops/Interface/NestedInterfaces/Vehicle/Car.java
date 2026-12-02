package Oops.Interface.NestedInterfaces.Vehicle;

public class Car implements  Vehicle,Vehicle.Engine{

    @Override
    public void run() {
        System.out.println("Vehicle is running ");
    }

    @Override
    public void start() {
        System.out.println("Engine is started ");
    }
}
