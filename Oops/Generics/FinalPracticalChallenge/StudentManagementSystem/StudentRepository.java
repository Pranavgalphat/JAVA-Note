package Oops.Generics.FinalPracticalChallenge.StudentManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class StudentRepository<T> implements Repository<T> {
    List<T> data = new ArrayList<>();
    @Override
    public void add(T value) {
        data.add(value);
    }

    @Override
    public T get(int index) {
        return data.get(index);
    }

    @Override
    public void update(int index, T value) {
       data.set(index,value);
    }


    @Override
    public void display() {
        for (T value : data) {
            System.out.println(value);
        }
    }

    public static <T> T findFirst(List<T> list, T target){
        for (T value : list){
            if(value.equals(target)){
               return value;
            }
        }
        return null;
    }

    public static double calculateAverage(List<? extends Number> list){
        double sum = 0;
        for (Number num : list) {
            sum += num.doubleValue();
        }
        return sum/list.size();
    }
    public static void addMarks(List<? super Double> list){
        list.add(10.0);
        list.add(20.0);
        list.add(30.0);
        list.add(40.0);
        list.add(50.0);
    }
    public static void displayList(List<?> list){
        for(Object num: list){
            System.out.println(num);
        }
    }
}
