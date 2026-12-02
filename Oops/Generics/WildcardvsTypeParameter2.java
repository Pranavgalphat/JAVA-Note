package Oops.Generics;

public class WildcardvsTypeParameter2<T> {
    private T value;
    WildcardvsTypeParameter2(T value){
        this.value=value;
    }

    public T getValue() {
        return value;
    }

    public static <T extends Number> double square(T value){
        return value.doubleValue()*value.doubleValue();
    }
    public static double sum(WildcardvsTypeParameter2 <? extends Number>a,
                             WildcardvsTypeParameter2 <? extends Number>b){
        return a.value.doubleValue()+b.value.doubleValue();
    }
    public static void display(WildcardvsTypeParameter2<?> print){
        System.out.println(print.getValue());
    }

    public static void main(String[] args) {
        WildcardvsTypeParameter2<Integer> a =new WildcardvsTypeParameter2<>(10);
        WildcardvsTypeParameter2<Double> b=new WildcardvsTypeParameter2<>(10.2);
        WildcardvsTypeParameter2<Float> c =new WildcardvsTypeParameter2<>(10.22f);
        WildcardvsTypeParameter2<String> d =new WildcardvsTypeParameter2<>("pranav");

        System.out.println("Integer square : "+square(a.value));
        System.out.println("Double square  : "+square(b.value));
        System.out.println("Float square   : "+square(c.value));

        System.out.println("Sum of a and b : "+sum(a,b));
        System.out.println("Sum of a and c : "+sum(a,c));

        display(a);
        display(b);
        display(c);
        display(d);
    }
}
