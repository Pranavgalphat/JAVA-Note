package Oops.ExceptionHandling._1Fundamentals;

public class Divide1 {
    public static void main(String[] args) {
        try{
            int a = 10;
            int b = 0;
            int result = a/b;
            System.out.println("result : "+result);
        }catch (ArithmeticException e){
            System.out.println("Cannot divide by zero");
        }
        System.out.println("Program finished");
    }
}