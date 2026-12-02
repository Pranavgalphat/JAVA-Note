package Oops.Generics.GenericConstructor;

public class Product<T>{
       T productId;
       String productName;
       private Number price;
       public  <U extends Number> Product(T productId, String productName, U price){
           this.productId=productId;
           this.productName=productName;
           this.price=price;
       }

       public void displayProduct(){
           System.out.println("Product ID     : "+productId+
                              "\nProduct Name : "+productName+
                              "\nPrice        : "+price);
       }

}