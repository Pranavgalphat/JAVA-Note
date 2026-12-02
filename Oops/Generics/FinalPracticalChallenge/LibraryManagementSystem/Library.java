package Oops.Generics.FinalPracticalChallenge.LibraryManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class Library<T>implements Repository<T>{
    List<T> data = new ArrayList<>();
    @Override
    public void add(T item) {
        data.add(item);
    }

    @Override
    public T get(int index) {
        return data.get(index);
    }

    @Override
    public void update(int index, T item) {
        data.set(index,item);
    }

    @Override
    public void display() {
        for(Object num : data){
            System.out.println(num);
        }
    }
    public static <T> T findFirst(List<T> list, T target){
        for(T value :list){
            if(value.equals(target)) return value;
        }
        return null;
    }
    public static double calculateAverage(List<? extends Number> price){
        double sum = 0;
        for (Number num : price) {
            sum += num.doubleValue();
        }
        return sum/price.size();
    }
    public static void addPrices(List<? super Double> prices){
        prices.add(1000.0);
        prices.add(2000.0);
        prices.add(3000.0);
        prices.add(4000.0);
        prices.add(5000.0);
    }
    public static void displayList(List<?> list){
        for(Object num : list){
            System.out.println(num);
        }
    }
}
