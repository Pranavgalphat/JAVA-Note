package Oops.Generics.Genericinterface.Employee;

public class Product {
    String name;
    int productId;
    double price;
    Product(String name,int productId,double price){
        this.name=name;
        this.productId=productId;
        this.price=price;
    }
    @Override
    public String toString() {
        return "Name: " + name +
                "\nProductId : " + productId +
                "\nPrice: " + price;
    }
}