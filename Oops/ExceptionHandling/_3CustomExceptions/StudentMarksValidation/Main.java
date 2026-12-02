package Oops.ExceptionHandling._3CustomExceptions.StudentMarksValidation;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Marks your Marks : ");
        double marks = sc.nextDouble();
        Student student = new Student(marks);
        try {
            student.validateMarks(marks);
        }catch (InvalidMarksException e){
            System.out.println(e.getMessage());
        }
        System.out.println("Validation completed");
    }
}
