package Oops.Interface.NestedInterfaces.Computer;

public class laptop implements Computer.USB,Computer.HDMI,Computer.Keyboard{

    @Override
    public void connectUSB() {
        System.out.println("USB connected to Laptop");
    }

    @Override
    public void connectHDMI() {
        System.out.println("HTML connected to Laptop");
    }
    @Override
    public void connectKeyboard() {
        System.out.println("Keyboard connected to Laptop");
    }

}
