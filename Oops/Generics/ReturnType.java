package Oops.Generics;

public class ReturnType {
    public static <T> T getFirst(T []array){
        return array[0];
    }
    public static <T> T getLast(T []array){
        int length = array.length;
        return array[length-1];
    }

    public static void main(String[] args) {
        ReturnType returnType = new ReturnType();
        Integer[] numbers = {10, 20, 30};
        String[] names = {"Pranav", "Rahul"};
        String result1 = returnType.getFirst(names);
        Integer result2 = returnType.getFirst(numbers);
        System.out.println(result1);
        System.out.println(result2);
        System.out.println(getLast(names));
        System.out.println(getLast(numbers));
    }
}
