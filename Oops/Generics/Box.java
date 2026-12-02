package Oops.Generics;

public class Box<T>{
    T value ;

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public static <T> void printArray(T[] array) {
        for(T element :array) {
            System.out.print(element+",");
        }
    }

    public static void main(String[] args) {
        int value = 10;
        String name = "pranav";
        Double d = 12.33;
        Box<Integer> box1 = new Box<>();
        Box<String> box2 = new Box<>();
        Box<Double> box3 = new Box<>();
        box1.setValue(value);
        box2.setValue(name);
        box3.setValue(d);
        System.out.println( box1.getValue());
        System.out.println( box2.getValue());
        System.out.println( box3.getValue());
        Integer [] num = {10,20,30,40};
        String[] names = {"Pranav", "Rahul", "Aman"};
        Double[] prices = {10.5, 20.5, 30.5};
        box1.printArray(num);
        System.out.println();
        box2.printArray(names);
        System.out.println();
        box3.printArray(prices);
    }
}
