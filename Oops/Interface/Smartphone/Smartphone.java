package Oops.Interface.Smartphone;

public class Smartphone implements Camera,GPS {

    @Override
    public void takePhoto() {
        System.out.println("Camera take Photo...");
    }

    @Override
    public void getLocation() {
        System.out.println("Camera get Location...");
    }
}
