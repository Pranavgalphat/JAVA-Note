package Oops.Oops_basic;

import java.util.Scanner;

public class _7_prectice_Constructor {
    public static class Student{
        String name ;
        int RollNo;
        double Cgpa;
        String result;
        Student(String Name, int RollNo, double Cgpa){
            this.name= Name;
            this.RollNo= RollNo;
            this.Cgpa=Cgpa;
            String result;
            if(Cgpa >= 5)  result = "pass";
            else result= "fail";
            this.result=result;
        }
        void print(){
            System.out.println("============================");
            System.out.println("Name   : "+ name);
            System.out.println("RollNo : "+RollNo);
            System.out.println("Cgpa   : "+Cgpa);
            System.out.println("Result : "+result);
        }
    }

   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter your Name : ");
       String Name = sc.nextLine();
       System.out.print("Enter your RollNO : ");
       int RollNo = sc.nextInt();
       System.out.print("Enter your Cgpa : ");
       double cgpa = sc.nextDouble();
       Student s1 = new Student(Name,RollNo,cgpa);
       s1.print();
    }
}
