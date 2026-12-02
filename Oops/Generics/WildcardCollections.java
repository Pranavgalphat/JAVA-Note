package Oops.Generics;

import java.util.ArrayList;
import java.util.List;

public class WildcardCollections <T> {
    T value ;
    WildcardCollections(T value){
        this.value=value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public static double findSum(List<? extends Number> list){
       double sum = 0;
       for (Number element : list){
          sum+=element.doubleValue();
       }
       return sum;
    }

    public static void addIntegers(List<? super Integer>list){
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
    }

    public static void printList(List<?> list) {
        for (Object value : list) {
            System.out.println(value);
        }
    }

    public static void main(String[] args) {

        List<Integer> integers  = new ArrayList<>();
        List<Double> doubles   = new ArrayList<>();
        doubles.add(10.5);
        doubles.add(6.0);

        List<Number> numbers    = new ArrayList<>();
        List<Object> objects    = new ArrayList<>();

        System.out.println("Integers : "+findSum(integers));
        System.out.println("Double   : "+findSum(doubles));

        addIntegers(integers);
        addIntegers(numbers);
        addIntegers(objects);

        System.out.println("Integer List:");
        printList(integers);
        System.out.println("Double List:");
        printList(doubles);
        System.out.println("Object List:");
        printList(objects);
    }
}
