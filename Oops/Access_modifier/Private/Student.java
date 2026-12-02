package Oops.Access_modifier.Private;

public class Student {
    private String name;
    private int age;

    Student(String name, int age){
        this.name = name;
        this.age = age;
    }
    void display(){
        System.out.println("NAME : "+name);
        System.out.println("AGE  : "+age);
    }
}