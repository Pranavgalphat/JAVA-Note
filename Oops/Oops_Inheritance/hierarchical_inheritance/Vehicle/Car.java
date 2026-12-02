package Oops.Oops_Inheritance.hierarchical_inheritance.Vehicle;

public class Car extends Vehicle {
    int doors;

    Car(String brand,int Speed,int doors){
        super( brand, Speed);
        this.doors= doors;
    }
    @Override
    void display(){
        super.display();
        System.out.println("Doors : "+doors);
    }
}
