package Oops.ExceptionHandling._1Fundamentals.ExceptionHierarchy;

public class arrayIndexOutOfBoundsException {
    public static void main(String[] args) {
        int[] arr = {10,20,30,0};
        try{
            System.out.println(arr[5]);
        }  catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Array index error");
        }
        try{
            System.out.println(arr[0]/arr[3]);
        }
        catch (ArithmeticException e){
            System.out.println("ArithmeticException Error ");
        }
        System.out.println("Program finished");
    }
}
