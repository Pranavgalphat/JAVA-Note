package Oops.ExceptionHandling._1Fundamentals;

public class MultiplecatchBlocks {
    public static void main(String[] args) {
        try {
            int[] numbers = {10, 20, 30};
            System.out.println(numbers[5]);

            int a =10;
            int b =0;
            int result = a/b;
            System.out.println(result);
        } catch (ArithmeticException e){
            System.out.println("Cannot divide by zero");
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Out Of Bounds Exception found");
        }
        System.out.println("Program completed");
    }
}
