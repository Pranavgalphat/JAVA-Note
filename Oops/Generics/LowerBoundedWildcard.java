package Oops.Generics;

public class LowerBoundedWildcard <T>{
    T value;
    LowerBoundedWildcard(T value){
        this.value=value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public static void AddInteger(LowerBoundedWildcard<? super Integer> lower){
        lower.setValue(100);
    }
   public static void main(String[] args) {
        LowerBoundedWildcard<Integer> a = new LowerBoundedWildcard<>(100);
        LowerBoundedWildcard<Number>  b = new LowerBoundedWildcard<>(100);
        LowerBoundedWildcard<Object>  c = new LowerBoundedWildcard<>("hello");

        AddInteger(a);
        AddInteger(b);
        AddInteger(c);

       System.out.println("Integer Box: " + a.getValue());
       System.out.println("Number Box: " + b.getValue());
       System.out.println("Object Box: " + c.getValue());
    }
}