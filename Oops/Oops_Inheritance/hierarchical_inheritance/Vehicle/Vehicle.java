package Oops.Oops_Inheritance.hierarchical_inheritance.Vehicle;

public class Vehicle {
    String brand;
    int Speed;

    Vehicle(String brand,int Speed){
        this.brand = brand;
        this.Speed = Speed;
    }
    void display(){
        System.out.println("Vehicle Brand : "+brand);
        System.out.println("Vehicle Speed : "+Speed);
    }
}
