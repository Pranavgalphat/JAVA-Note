package Oops.Interface.Vehicle;

public interface Vehicle {
    abstract void start();

    default void stop() {
        System.out.println("Vehicle stopped");
    }

    public static void vehicleInfo() {
        System.out.println("Vehicles are used for transportation.");
    }
}
