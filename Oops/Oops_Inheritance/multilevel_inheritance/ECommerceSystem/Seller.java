package Oops.Oops_Inheritance.multilevel_inheritance.ECommerceSystem;

public class Seller extends User{
    String shopName;
    double totalSales;

    Seller( String name,int userid,String email,String shopName,double totalSales){
        super(name,userid,email);
        this.shopName=shopName;
        this.totalSales=totalSales;
    }
    @Override
    void display() {
        super.display();
        System.out.println("Shop Name       : "+shopName);
        System.out.println("Total Sales     : "+totalSales);
    }
}
