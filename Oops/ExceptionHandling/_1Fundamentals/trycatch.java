package Oops.ExceptionHandling._1Fundamentals;

public class trycatch {
    public static void main (String []args){
        try {
            int[] numbers = {10, 20, 30};
            System.out.println(numbers[5]);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Out Of Bounds Exception found");
        }
        System.out.println("Execution completed");
    }
}