package Oops.Oops_Inheritance.multilevel_inheritance.ECommerceSystem;

public class User {
    String name;
    int userid;
    String email;

    User(String name,int userid,String email){
        this.name = name;
        this.userid = userid;
        this.email = email;
    }
    void display(){
        System.out.println("-------------- Details----------------");
        System.out.println("Name            : "+ name);
        System.out.println("Userid          : "+userid);
        System.out.println("Email           : "+ email);
    }
}
