package Oops.Oops_polymorphism.CalculatorSystem;

public class ScientificCalculator extends Calculator{
    @Override
    void display() {
        super.display();
        System.out.println("ScientificCalculator");
    }
    double calculatePower(double base, double exponent) {
        if (exponent == 0.0) {
            return 1.0;
        }
        double result = 1.0;
        double absExponent = exponent < 0 ? -exponent : exponent;

        // Multiply base for the absolute value of the exponent
        for (long i = 0; i < (long) absExponent; i++) {
            result *= base;
        }
        return result;
    }
}
