package Oops.Oops_basic;

public class _4_PassingClassesToMethod {
    static class Car{
        int seats;
        double length;
        String type;
        int torque;
        void print(){
            System.out.println(seats+" "+length+" "+type+" "+torque);
        }
    }
    public static void main(String[] args) {
        Car c = new Car();
        c.seats=5;
        c.length=3.99;
        c.type ="kia";
        c.torque= 178;
        change(c);
        c.print();
    }

    static void change(Car x) {
        x.seats =4;
    }
}
