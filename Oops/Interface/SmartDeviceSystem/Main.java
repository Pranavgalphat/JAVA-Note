package Oops.Interface.SmartDeviceSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Smart Phone Brand : ");
        String brand = sc.nextLine();

        Device d = new SmartPhone(brand);
        Connectable c = new SmartPhone(brand);
        Chargeable ch = new SmartPhone(brand);
        d.displayBrand();
        d.powerOn();
        c.connect();
        ch.charge();
    }
}
