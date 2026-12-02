package Oops.Generics;

public class BoundedGenericClass2<T extends Number> {
    T value;
    BoundedGenericClass2(T value){
        this.value=value;
    }
    public double square(){
        return value.doubleValue()*value.doubleValue();
    }
    public double cube(){
        return value.doubleValue()*value.doubleValue()*value.doubleValue();
    }

    public static void main(String[] args) {
        BoundedGenericClass2<Integer> a = new BoundedGenericClass2<>(10);
        BoundedGenericClass2<Double> b = new BoundedGenericClass2<>(12.5);
        BoundedGenericClass2<Float> c = new BoundedGenericClass2<>(5.5f);
        System.out.println( "Integer square : "+a.square());
        System.out.println( "Double square  : "+b.square());
        System.out.println( "Float square   : "+c.square());

        System.out.println( "Integer cube : "+a.cube());
        System.out.println( "Double cube  : "+b.cube());
        System.out.println( "Float  cube  : "+c.cube());
    }
}
