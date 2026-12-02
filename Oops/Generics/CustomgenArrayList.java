package Oops.Generics;

import java.util.Arrays;
import java.util.Objects;

public class CustomgenArrayList <T>{
    private Object[] data;
    private static int DEFAULT_SIZE = 10;
    private int size = 0;// index

    CustomgenArrayList(){
        data = new Object[DEFAULT_SIZE];
    }

    @Override
    public String toString() {
        return "CustomgenArrayList{" +
                "data=" + Arrays.toString(data) +
                ", size=" + size +
                '}';
    }

    public void add(T num){
        if(isFull()){
            resize();
        }
        data[size++] = num;
    }
    private void resize(){
        Object[] temp = new Object[data.length*2];

        for (int i = 0; i < data.length; i++) {
            temp [i] = data[i];
        }
        data = temp;
    }
    private boolean isFull(){ return size == data.length;}

    public T remove(){
        T Remove = (T)(data[--size]);
        return Remove;
    }
    public  T get (int index){
        return  (T)data[index];
    }
    public int size (){return size;}

    public void set(int index ,T value){
        data[index] =  value;
    }


    public static void main(String[] args) {
        //  ArrayList list = new ArrayList();
        CustomgenArrayList list = new CustomgenArrayList();
//        list.add(3);
//        list.add(5);
//        list.add(9);
//        System.out.println(list);
        for (int i = 0; i < 14; i++) {
            list.add(2*i);
        }
        System.out.println(list);
    }
}
