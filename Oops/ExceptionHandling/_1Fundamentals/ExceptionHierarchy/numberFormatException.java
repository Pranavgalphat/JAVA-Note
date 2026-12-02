package Oops.ExceptionHandling._1Fundamentals.ExceptionHierarchy;

public class numberFormatException {
    public static void main(String[] args) {
        try {
            String value = "abc123";
            Integer.parseInt(value);
        }catch (NumberFormatException e ){
            System.out.println(e.getMessage());
        }
        System.out.println("Program completed");
    }
}
