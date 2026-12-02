package Oops.Interface.SmartDeviceSystem;

public abstract class Device {
    private String brand;
   protected Device(String brand){
        this.brand=brand;
    }
   public String getBrand(){
        return brand;
    }
    abstract void powerOn();
    public void displayBrand(){
        System.out.println("Brand  : "+brand);
    }
}
