package Oops.ExceptionHandling._1Fundamentals.ExceptionHierarchy;

public class illegalArgumentException {
    static void setPrice(double price){
        if(price <= 0){
            throw new IllegalArgumentException("Invalid price");
        }else System.out.println("Valid price");
    }
    static void setAge(int age) {
        if(age < 0){
            throw new IllegalArgumentException("Age cannot be negative");
        }else System.out.println("Valid age : "+age);
    }
    public static void main(String[] args) {
        try {
            setAge(-12);
        }catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            setPrice(-100.0);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        System.out.println("Program completed");
    }
}
