package Oops.Interface.FunctionalInterface.ProductManagementSystem;

import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {

        ArrayList<Product> product = new ArrayList<>(6);
        product.add(new Product("Laptop     " ,60000 ,"Electronics"));
        product.add(new Product("Phone      " ,30000 ,"Electronics"));
        product.add(new Product("Shoes      " ,2500  ,"Fashion"));
        product.add(new Product("TShirt     " ,1000  ,"Fashion"));
        product.add(new Product("Book       " ,500   ,"Education"));
        product.add(new Product("Headphones " ,60000 ,"Electronics"));


        Predicate<Product> expensive = (Product)   -> Product.getPrice() >= 3000;
        Predicate<Product> electronics =(Product) -> Product.getCategory().equals("Electronics");
        Predicate<Product> expensiveAndElectronics = expensive.and(electronics);

        Consumer<Product> productPrint = Product -> {
            System.out.println("Name     : " + Product.getName());
            System.out.println("Price    : " + Product.getPrice());
            System.out.println("Category : " + Product.getCategory());
            System.out.println();
        };

        Function<Product,Double> discountedPrice = (Product) ->{
            double DiscountedPrice = Product.getPrice()-(Product.getPrice()*0.10);
            return DiscountedPrice;
        };

        Function<Product,Double>  getPrice = (Product) -> Product.getPrice();
        Function<Double, Double> discount = (price) ->  price - (price * 0.10);
        Function<Product,Double> finalPrice = getPrice.andThen(discount);

        Supplier<String> text = ()->"Product processing completed!";

        System.out.println("===== EXPENSIVE PRODUCTS =====");
        for (Product Product : product) {
            if (expensive.test(Product)) {
                productPrint.accept(Product);
            }
        }


        System.out.println("===== ELECTRONICS + EXPENSIVE =====");

        for (Product Product : product) {
            if(expensiveAndElectronics.test(Product)){
                productPrint.accept(Product);
            }
        }
         System.out.println(
        );
        System.out.println("===== DISCOUNTED PRICE =====");

        for (Product Product : product){
            if(expensiveAndElectronics.test(Product)){
                System.out.println(Product.getName()+" → "+discountedPrice.apply(Product));
            }
        }
        System.out.println();

        System.out.println("===== FUNCTION CHAINING =====");
        System.out.println( );
        for (Product Product : product){
            if(expensiveAndElectronics.test(Product)){
                System.out.println(Product.getName()+" → "+finalPrice.apply(Product));
            }
        }
        System.out.println();
        System.out.println(text.get());
    }
}
