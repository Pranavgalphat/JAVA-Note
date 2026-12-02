package Oops.Oops_polymorphism.CalculatorSystem;

public class Main {
    public static void main(String[] args) {
        Calculator calcu1 = new BasicCalculator();
        calcu1.display();
        calcu1.calculate(5,6);
        System.out.println(calcu1.calculate(5,6));
        System.out.println(calcu1.calculate(5.3,6.4));
        System.out.println(calcu1.calculate(9,5,9));

        Calculator calcu2 = new ScientificCalculator();
        System.out.println(((ScientificCalculator) calcu2).calculatePower(2,2));
        calcu2.display();
    }
}
