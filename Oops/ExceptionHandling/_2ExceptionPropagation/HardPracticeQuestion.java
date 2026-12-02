package Oops.ExceptionHandling._2ExceptionPropagation;

public class HardPracticeQuestion {
    public static void main(String[] args) {
        methodA();
        System.out.println("Program completed");
    }

    public static void methodA() {
        try {
            methodB();
        }catch (ArithmeticException e ){
            System.out.println(e.getMessage());
        }
        System.out.println("Method A completed");
    }

    public static void methodB() {
        try {
            methodC();
        }catch (NullPointerException e){
            System.out.println(e.getMessage());
        }
    }

    public static void methodC() {

            int result = 10/0;
            System.out.println(result);
    }
}
