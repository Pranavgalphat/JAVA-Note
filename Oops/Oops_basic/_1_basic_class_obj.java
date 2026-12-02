package Oops.Oops_basic; // This class belongs to the Oops package

import java.util.Scanner; // Imports Scanner class for taking user input

public class _1_basic_class_obj {

    // Creating our own data type (Class)
    public static class Student {

        // Data members (Properties/Attributes) of Student
        String name;
        int rollNo;
        float cgpa;
    }

    // Main method - Program execution starts from here
    // NOTE: It should be 'public static void main'
     public static void main(String[] args) {

        // Creating Scanner object for user input
        Scanner sc = new Scanner(System.in);

        // Creating an object (instance) of Student class
        Student s1 = new Student();// declaration

        // Assigning values to the object's variables
        s1.name = "Pranav Galphat";
        s1.rollNo = 166;
        s1.cgpa = 69.09f;

        // Printing the student's details
        System.out.println(s1.name + " " + s1.rollNo + " " + s1.cgpa);

        Student s2 = new Student();
        s2.name = "piyush pawar";
        s2.rollNo = 163;
        s2.cgpa = 64.46f;
        System.out.println(s2.name + " " + s2.rollNo + " " + s2.cgpa);

        Student s3 = new Student();
        s3.name = "kunika bopche";
        s3.rollNo = 128;
        s3.cgpa = 73.00f;
        System.out.println(s3.name + " " + s3.rollNo + " " + s3.cgpa);
        s1.cgpa =8.00f;
        System.out.println(s1.name + " " + s1.rollNo + " " + s1.cgpa);
        // Closing Scanner to free resources
        sc.close();
    }
}



