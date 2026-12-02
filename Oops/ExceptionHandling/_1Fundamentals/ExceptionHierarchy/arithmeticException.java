package Oops.ExceptionHandling._1Fundamentals.ExceptionHierarchy;

public class arithmeticException {
    public static void main(String[] args) {
       try{
           int a = 20;
           int b = 0;
           int result = a/b;
           System.out.println(result);
       }catch (ArithmeticException e){
           System.out.println("Cannot divide by zero");
       }
        System.out.println("Calculation completed");
    }
}
