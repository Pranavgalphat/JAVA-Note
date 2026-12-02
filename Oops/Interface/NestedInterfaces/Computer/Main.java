package Oops.Interface.NestedInterfaces.Computer;

public class Main {

        public static void main(String[] args) {
            Computer.USB usb = new laptop();
            usb.connectUSB();
            Computer.HDMI hdmi = new laptop();
            hdmi.connectHDMI();
            Computer.Keyboard keyboard = new laptop();
            keyboard.connectKeyboard();
        }
}