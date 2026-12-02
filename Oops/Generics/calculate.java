package Oops.Generics;


public class calculate {
    public static <T extends Number> double calculateSquare(T value){
      double num = value.doubleValue();
      return num*num;
    }

    public static void main(String[] args) {
        Integer a = 10;
        Double b = 12.5;
        Float c = 5.5f;
        Long d = 20L;
        calculate cal = new calculate();
        System.out.println("Integer square : "+  cal.calculateSquare(a));
        System.out.println("Double square  : "+  cal.calculateSquare(b));
        System.out.println("Float square   : "+  cal.calculateSquare(c));
        System.out.println("Long square    : "+cal.calculateSquare(d));
    }
}
