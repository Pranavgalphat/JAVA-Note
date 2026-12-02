package Oops.Generics.Genericinterface.Student;

import java.util.Scanner;

public class StudentRepository implements Repository<Student> {
    private Student student;

    @Override
    public void save(Student data){
        this.student=data;
    }

    @Override
    public Student get(){
        return student;
    }

    @Override
    public void update(Student data){
        student = data;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Name : ");
        String name = sc.nextLine();
        System.out.print("Roll Number : ");
        int rollNumber = sc.nextInt();
        System.out.print("Cgpa : ");
        double cgpa = sc.nextDouble();
        Student s1 = new Student(name,rollNumber,cgpa);
        Student s2 = new Student(name,rollNumber,9.9);
        Repository<Student> repository = new StudentRepository();
        repository.save(s1);
        System.out.println("\nBefore Update:\n");
        System.out.println(repository.get());


        repository.update(s2);
        System.out.println("\nAfter Update:\n");
        System.out.println(repository.get());
    }
}
