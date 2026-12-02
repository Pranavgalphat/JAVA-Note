package Oops.Interface.Smartphone;

public class Main {
    public static void main(String[] args) {
        Camera c = new Smartphone();
        GPS g = new Smartphone();
        c.takePhoto();
        g.getLocation();
    }
}
