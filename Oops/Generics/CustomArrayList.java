package Oops.Generics;
import java.util.Arrays;

public class CustomArrayList {
    private int [] data;
    private static int DEFAULT_SIZE = 10;
    private int size = 0;

    public CustomArrayList(){
        this.data = new int[DEFAULT_SIZE];
    }

    public void add(int num){
        if(this.isFull()){
            Resize();
        }
        data[size++] = num;
    }
    private void Resize(){
        int[] temp = new int[DEFAULT_SIZE*2];

        for (int i = 0; i < data.length; i++) {
            temp [i] = data[i];
        }
        data = temp;
    }
    private boolean isFull(){
        return size == data.length;
    }

    public int Remove(){
        int Remove = data[--size];
        return Remove;
    }

    public void set(int index ,int value){
         data[index]=value;
    }

    @Override
    public String toString() {
        return "CustomArrayList{" +
                "data=" + Arrays.toString(data) +
                ", size=" + size +
                '}';
    }

    public int get(int index){
        return data[index];
    }

   public static void main(String[] args) {
     //  ArrayList list = new ArrayList();
       CustomArrayList list = new CustomArrayList();
       list.add(3);
       list.add(5);
       list.add(9);
       System.out.println(list);
   }
}
