package Oops.ExceptionHandling._1Fundamentals;

public class Throw {
    static void validateAge(int age){
        if(age<18){
            throw new IllegalArgumentException("Age must be 18 or above");
        }else System.out.println("Eligible");
    }
    public static void main(String[] args) {
        try {
            int age = 17;
            validateAge(age);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        System.out.println("Program completed");
    }
}
