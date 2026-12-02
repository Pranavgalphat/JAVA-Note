package Oops.Interface.FunctionalInterface.ProductManagementSystem;

import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Product {
    private String name;
    private double price;
    private String category;

    public Product(String name,double price,String category){
        this.name = name;
        this.price = price;
        this.category=category;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }
}
