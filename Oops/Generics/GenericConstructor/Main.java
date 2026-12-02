package Oops.Generics.GenericConstructor;

public class Main {
    public static void main(String[] args) {
        Product<Integer> a = new Product<Integer>(101,"POCO x7 pro",23999);
        Product<String>  b =  new Product<String>(""+201.0,"Realme P1",19000);
        Product<String>  c =  new Product<String>(""+301.0f,"Realme P3 pro",22999);
        a.displayProduct();
        b.displayProduct();
        c.displayProduct();
    }
}
