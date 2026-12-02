package Oops.Interface.SmartDeviceSystem;

public class SmartPhone extends Device implements Connectable,Chargeable {

    public SmartPhone(String brand) {
        super(brand);
    }

    @Override
    public void charge() {
        System.out.println("Charging....");
    }

    @Override
    public void connect() {
        System.out.println("Connect....");
    }

    @Override
    void powerOn() {
        System.out.println("Power On....");
    }
}
