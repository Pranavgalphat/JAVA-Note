package Oops.Generics;

public class Wildcard <T>{

    T value;
    Wildcard(T value){
        this.value=value;
    }

    public T getValue() {
        return value;
    }

    public static void printBox(Wildcard<?> box){
        System.out.println(box.getValue());
    }
    public static void main(String[] args) {
        Wildcard<Integer> integerWildcard = new Wildcard<>(100);
        Wildcard<String> string = new Wildcard<>("Hello");
        Wildcard<Double> doubleWildcard = new Wildcard<>(25.5);
        printBox(integerWildcard);
        printBox(string);
        printBox(doubleWildcard);
    }
}
