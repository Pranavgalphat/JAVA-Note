package Oops.Oops_Inheritance.multilevel_inheritance.ECommerceSystem;

public class PremiumSeller extends Seller {
    String membershipLevel;
    double discountRate;

    PremiumSeller( String name,int userid, String email ,String shopName,double totalSales, String membershipLevel,
    double discountRate){
        super(name, userid, email, shopName, totalSales);
        this.membershipLevel = membershipLevel;
        this.discountRate = discountRate;
    }
    @Override
    void display(){
        super.display();
        System.out.println("MembershipLevel : "+membershipLevel);
        System.out.println("DiscountRate    : "+discountRate);
        System.out.println("-------------------------------------");
    }
}
