package Oops.Generics.FinalPracticalChallenge.StudentManagementSystem;

import java.util.ArrayList;
import java.util.List;

import static Oops.Generics.FinalPracticalChallenge.StudentManagementSystem.StudentRepository.*;

public class Main {
    public static void main(String[] args) {
        StudentRepository<Student> repository = new StudentRepository<>();
        Student s1 = new Student(101, "Pranav", 85.5);
        Student s2 = new Student(102, "Rahul", 78.0);
        Student s3 = new Student(103, "Aman", 91.5);
        repository.add(s1);
        repository.add(s2);
        repository.add(s3);
        repository.display();
        System.out.println(repository.get(1));
        Student updated = new Student(102, "Rahul", 88.5);
        repository.update(1, updated);
        repository.display();
        List<Student> students = new ArrayList<>();
        students.add(s1);
        students.add(s2);
        students.add(s3);
        Student result = findFirst(students, s1);
        System.out.println(result);
        List<Double> marks = new ArrayList<>();
        marks.add(85.5);
        marks.add(78.0);
        marks.add(91.5);
        System.out.println(calculateAverage(marks));
        List<Double> doubleMarks = new ArrayList<>();
        addMarks(doubleMarks);
        List<Number> numberMarks = new ArrayList<>();
        List<Object> objectMarks = new ArrayList<>();

        addMarks(numberMarks);
        addMarks(objectMarks);
        displayList(students);
        displayList(doubleMarks);

    }
}
