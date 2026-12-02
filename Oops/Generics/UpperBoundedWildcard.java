package Oops.Generics;

public class UpperBoundedWildcard <T>{
    T value;
    UpperBoundedWildcard(T value){
        this.value=value;
    }

    public T getValue() {
        return value;
    }

    public static double sum(UpperBoundedWildcard <? extends Number> upper1,
                             UpperBoundedWildcard <? extends Number> upper2){
        return upper1.getValue().doubleValue()+upper2.getValue().doubleValue();
    }
    public static void main(String[] args) {
        UpperBoundedWildcard<Integer> a = new UpperBoundedWildcard<>(10);
        UpperBoundedWildcard<Double> b = new UpperBoundedWildcard<>(20.5);
        System.out.println(sum(a,b));
    }
}
