package Oops.ExceptionHandling._3CustomExceptions.validateAge;

public class Main{
    public static void validateAge(int age) throws InvalidAgeException {
        if(age<18){
            throw new InvalidAgeException("Age must be 18 or above");
        }
        System.out.println("Eligible");
    }
    public static void main(String[] args) {
        try {
            validateAge(16);
        }catch (InvalidAgeException e){
            System.out.println(e.getMessage());
        }
        System.out.println("Program completed");
    }
}
