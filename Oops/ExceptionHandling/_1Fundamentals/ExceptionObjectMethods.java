package Oops.ExceptionHandling._1Fundamentals;

public class ExceptionObjectMethods {
    public static void main(String[] args) {
        try {
            int a = 20 ;
            int b = 0;
            int result = a / b ;
            System.out.println(result);
        }catch (ArithmeticException e){
            System.out.println("Cannot divide by zero");
            System.out.println(e.getMessage());
            System.out.println(e.toString());
            e.printStackTrace(); // this method is used to print expection
        }
        System.out.println("Program completed");
    }
}
