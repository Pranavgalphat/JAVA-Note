package Oops.ExceptionHandling._2ExceptionPropagation;

public class illegalArgumentException {
    public static void main(String[] args) {
        first();
        System.out.println("Program completed");
    }

        public static void second () {
            third();
        }

        public static void third () {
            throw new IllegalArgumentException("Invalid input");
        }

        public static void first () {
            try {
                second();
            }catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
    }