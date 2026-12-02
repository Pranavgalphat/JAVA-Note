package Oops.Oops_Inheritance.Inheritance_properties;

public class boxweight extends Box {
    double weight ;

    public boxweight(){
        this.weight = -1;
    }

    boxweight (boxweight other){
        super(other);
         weight = other.weight;
    }

    public boxweight(double l , double w, double h, double weight){
       super(l,w,h); // call the parent class constructor
        // used to initialise values present in parent class
        this.weight=weight;
    }
}