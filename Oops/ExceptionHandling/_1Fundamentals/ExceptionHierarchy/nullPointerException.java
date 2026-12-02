package Oops.ExceptionHandling._1Fundamentals.ExceptionHierarchy;

public class nullPointerException {
    public static void main(String[] args) {
        String city = null;
        try{
            System.out.println(city.toUpperCase());
        }catch (NullPointerException n){
            System.out.println("Null value detected");
        }
        System.out.println("Program finished");
    }
}
