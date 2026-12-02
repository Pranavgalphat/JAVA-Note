package Oops.Oops_Inheritance.hierarchical_inheritance.Vehicle;

public class Bike extends Vehicle{
    int engineCC;

    Bike(String brand,int Speed ,int engineCC){
        super(brand, Speed);
        this.engineCC=engineCC;
    }
    @Override
    void display(){
        super.display();
        System.out.println("Engine : " + engineCC + " CC");
    }
}
