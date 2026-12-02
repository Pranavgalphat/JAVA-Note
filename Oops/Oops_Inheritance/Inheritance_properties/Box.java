package Oops.Oops_Inheritance.Inheritance_properties;

public class Box {
//    private double length; if we use private then we not not use length in diffrent file
    double length;
    double width;
    double height;
    Box(){
        this.length = -2;
        this.width = -2;
        this.height = -2;
    }
    Box(double side){
        super(); //object class
        this.length = side;
        this.width = side;
        this.height = side;
    }

    Box(double length,double width,double height ){
        this.length = length;
        this.width = width;
        this.height = height;
    }
//    Box(Box old){ this is called copy constractor

//        this.length = old.length;
//        this.width = old.width;
//        this.height = old.height;
//    }

// both are same thing
    Box(Box other) { //this is using super keyword
        this.length = other.length;
        this.width = other.width;
        this.height = other.height;
    }

    void display(){
        System.out.println("----------------------");
        System.out.println("length : "+length);
        System.out.println("width  : "+width);
        System.out.println("height  : "+height);
    }
}
