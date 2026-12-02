package Oops.Interface.FunctionalInterface.Student_detail;

import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Student {
   private String name;
    private int Marks;

    public Student(String name,int Marks){
        this.name=name;
        this.Marks = Marks;
    }
    public int getMarks(){
        return Marks;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Name   : ");
        String name = sc.nextLine();
        System.out.print("Enter Marks  : ");
        int Marks = sc.nextInt();
        Predicate<Integer>  pass = marks -> marks >= 40;
        Predicate<Integer> Distinction = marks -> marks>=75;
        Predicate<Integer> Vaild = marks ->marks>=0 && marks <= 100;
        Predicate<Integer> passed = pass.and(Vaild);
        Predicate<Integer> goodStudent = passed.or(Distinction);
        Predicate<Integer> fail = pass.negate();

        Consumer<String> Name = text -> System.out.println("STUDENT NAME : "+text);
        Consumer<Integer> Marksprint = ( marks)-> System.out.println("STUDENT MARKS : "+marks);
        Function<Student,String> grade = Student -> {
            int marks = Student.getMarks();
            if (marks >= 90) {
                return "A+";
            } else if (marks >= 80) {
                return "A";
            } else if (marks >= 70) {
                return "B";
            } else if (marks >= 60) {
                return "C";
            } else if (marks >= 40) {
                return "D";
            } else {
                return "F";
            }
        };
        Function<Student, Integer> StudentMarks = Student -> {
            int studentMarks = Student.getMarks();
            return studentMarks;
        };
        Function<Integer, String> MarkObtained =(studentMarks) -> "Marks obtained:"+studentMarks ;
        Function<Student,String> Combine = StudentMarks.andThen(MarkObtained);
        Supplier<String> print = () -> "Result processing completed! ";
        Student student = new Student(name,Marks);
        Name.accept(name);
        Marksprint.accept(Marks);
        System.out.println("Passed : "+ passed.test(Marks));
        System.out.println("Grade: " + grade.apply(student));
        System.out.println(Combine.apply(student));
        System.out.println(print.get());
    }
}