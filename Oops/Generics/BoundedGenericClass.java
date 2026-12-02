package Oops.Generics;

public class BoundedGenericClass<T extends Number> {
   T value;
    BoundedGenericClass(T value ){
        this.value=value;
    }


    public double Square(T value){
      return value.doubleValue()*value.doubleValue();
    }

    public static void main(String[] args) {
       BoundedGenericClass<Integer> a = new BoundedGenericClass<>(10);
       BoundedGenericClass<Double> b = new BoundedGenericClass<>(12.5);
       BoundedGenericClass<Float> c = new BoundedGenericClass<>(5.5f);
        System.out.println( "Integer square : "+a.Square(a.value));
        System.out.println( "Double square  : "+b.Square(b.value));
        System.out.println( "Float square   : "+c.Square(c.value));
    }
}
