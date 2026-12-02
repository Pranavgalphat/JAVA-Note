package Oops.Generics.Genericinterface.InventorManagementSystem;

import Oops.Generics.Genericinterface.Storage.Storage;

import java.util.ArrayList;
import java.util.List;


public class Inventory<T> implements Storage<T>{
    T Item;
    @Override
    public void add(T item) {
        this.Item=item;
    }

    @Override
    public T get() {
        return Item;
    }

    @Override
    public void update(T item) {
        Item = item;
    }
    public static double calculateAverage(List<? extends Number> list){
        if (list.isEmpty()) {
            return 0.0;
        }
        double total = 0;
        for (Number save : list) {
            total += save.doubleValue();
        }
        return total / list.size();

    }
    public static void addPrices1(List<? super Integer> list){
        list.add(100);
        list.add(200);
        list.add(300);
        list.add(400);
        list.add(500);
    }
    public static void addPrices2(List<? super Double> list){
        list.add(100.5);
        list.add(200.5);
        list.add(300.5);
        list.add(400.5);
        list.add(500.5);
    }

    public static void addPrices3(List<? super Float> list){
        list.add(100.5f);
        list.add(200.5f);
        list.add(300.5f);
        list.add(400.5f);
        list.add(500.5f);
    }

    public static void display(List<?> list){
        for(Object value : list){
            System.out.println(value);
        }
    }
    public static void main(String[] args) {
        Storage<String>  a = new Inventory<>();
        Storage<Integer> b = new Inventory<>();
        Storage<Double>  c = new Inventory<>();

        List<Integer> integerList = new ArrayList<>();
        List<Double>  DoubleList = new ArrayList<>();
        List<Float>   FloatList = new ArrayList<>();
        List<Number>  NumberList = new ArrayList<>();
        List<Object>  ObjectList = new ArrayList<>();


        a.add("Laptop");
        b.add(50);
        c.add(25000.0);
        addPrices1(integerList);
        addPrices2(DoubleList);
        addPrices3(FloatList);
        addPrices2(NumberList);
        addPrices2(ObjectList);
        System.out.println("------ Storage ------");
        System.out.println("Product  : "+a.get());
        System.out.println("Quantity : "+b.get());
        System.out.println("Price    : "+c.get());
        System.out.println("------ Updated Storage ------");
        a.update("Gaming Laptop");
        System.out.println("Updated Product: "+a.get());
        System.out.println("------ Upper Bounded Wildcard ------");
        System.out.println("Integer Average : "+calculateAverage(integerList));
        System.out.println("Double Average  : "+calculateAverage(DoubleList));
        System.out.println("Float Average   : "+calculateAverage(FloatList));
        System.out.println("------ Lower Bounded Wildcard ------");
        System.out.println("Double List:");
        display(DoubleList);
        System.out.println("Number List:");
        display(NumberList);
        System.out.println("Object List:");
        display(ObjectList);
    }
}
