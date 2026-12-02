package Oops.Generics;

import java.util.ArrayList;
import java.util.List;

public class LowerBoundedWildcard2 <T>{
    private T value;

    LowerBoundedWildcard2(T value) {
        this.value = value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public static double calculateSum(List<? extends Number> list) {
        double sum = 0;

        for (Number num : list) {
            sum += num.doubleValue();
        }

        return sum;
    }

    public static void  AddInteger(List<? super Integer> list){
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

        // Integer List
        List<Integer> integerList = new ArrayList<>();

        // Double List
        List<Double> doubleList = new ArrayList<>();
        doubleList.add(10.5);
        doubleList.add(6.0);

        // Number List
        List<Number> numberList = new ArrayList<>();

        // Object List
        List<Object> objectList = new ArrayList<>();


        // Upper bounded wildcard
        System.out.println("Integer Sum: " + calculateSum(integerList));
        System.out.println("Double Sum: " + calculateSum(doubleList));

        // Lower bounded wildcard
        AddInteger(integerList);
        AddInteger(numberList);
        AddInteger(objectList);


        // Print Integer List
        System.out.println("Integer List:");
        printList(integerList);

        // Print Number List
        System.out.println("Number List:");
        printList(numberList);

        // Print Object List
        System.out.println("Object List:");
        printList(objectList);
    }

}
