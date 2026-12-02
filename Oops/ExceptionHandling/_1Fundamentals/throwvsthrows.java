package Oops.ExceptionHandling._1Fundamentals;

public class throwvsthrows {
    static void validateMarks(int marks){
        if(marks<0||marks>100){
            throw new IllegalArgumentException("Invalid marks");
        }else System.out.println("Valid marks");
    }
    public static void main(String[] args) {
        try {
            validateMarks(120);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        System.out.println("Program completed");
    }
}
