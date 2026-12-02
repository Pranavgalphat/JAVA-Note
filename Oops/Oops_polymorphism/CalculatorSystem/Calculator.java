package Oops.Oops_polymorphism.CalculatorSystem;

public class Calculator {

    int calculate(int a, int b){
        int sum1 =a+b;
        return sum1;
    }
    double calculate(double a, double b) {
        double sum2= a+b;
        return sum2;
    }
    int calculate(int a, int b, int c){
        int sum3 = a+b+c;
        return sum3;
    }
    void display(){
        System.out.println("Calculator");
    }
}
