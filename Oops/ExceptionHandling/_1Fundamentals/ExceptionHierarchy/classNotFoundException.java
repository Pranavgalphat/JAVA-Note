package Oops.ExceptionHandling._1Fundamentals.ExceptionHierarchy;

public class classNotFoundException {
    public static void main(String[] args) {
        try {
            Class.forName("StudentDemo");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Program completed");
    }
}