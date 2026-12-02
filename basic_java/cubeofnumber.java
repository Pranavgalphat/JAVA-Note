package basic_java;
import java.util.Scanner;

public class cubeofnumber {
    public static void main(String[] args) {
        System.out.println("cube of the number:");
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int cube = num1 * num1 * num1;
        System.out.println("The cube of the number is: " + cube);
    }
}