package Oops.Generics.Genericinterface.GenericNumberRepository;

import java.util.ArrayList;
import java.util.List;

public class DataStore <T> implements Repository<T>{
    private T data;

    @Override
    public void add(T value) {
        this.data =value;
    }

    @Override
    public T get() {
        return data;
    }

    @Override
    public void update(T value) {
        data=value;
    }

    public static double calculateSum(List<? extends Number> list){
        double sum = 0;
        for(Number num : list){
            sum += num.doubleValue();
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

    public static void addDouble(List<? super Double>list){
        list.add(3.3);
        list.add(3.3);
        list.add(3.3);
        list.add(3.3);
        list.add(3.3);
    }

    public static void addFloat(List<? super Float>list){
        list.add(6.0f);
        list.add(6.0f);
        list.add(6.0f);
        list.add(6.0f);
        list.add(6.0f);
    }


    public static void display(List<?>repository){
        for(Object value : repository) {
            System.out.println(value);
        }
    }
    public static void main(String[] args) {
        Repository<Integer> a = new DataStore<>();
        Repository<String>  b = new DataStore<>();
        Repository<Double>  c = new DataStore<>();
        Repository<Object>  d = new DataStore<>();

        List<Integer> list1 =  new ArrayList<>();
        List<Double> list2 = new ArrayList<>();
        List<Float> list3 = new ArrayList<>();

        a.add(10);
        b.add("Pranav");
        c.add(25.5);
        addIntegers(list1);
        addDouble(list2);
        addFloat(list3);

        System.out.println("------ Repository -----");
        System.out.println(a.get());
        System.out.println(b.get());
        System.out.println(c.get());
        System.out.println(d.get());

        System.out.println("----- Upper Bounded -----");
        System.out.println("Integer Sum : "+calculateSum(list1));
        System.out.println("Double Sum  : "+calculateSum(list2));
        System.out.println("Float Sum   : "+calculateSum(list3));

        System.out.println("----- Lower Bounded -----");
        System.out.println("Integer List:");
        display(list1);
        // Print Number List
        System.out.println("Number List : ");
        display(list2);
        // Print Object List
        System.out.println("Object List:");
        display(list3);

        a.update(100);
        System.out.println("Update a : "+a.get());
    }
}
