package Oops.Oops_basic;

import java.util.Scanner;

public class _11_main_static {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name : ");
        String name =sc.nextLine();
        System.out.print("Enter your age : ");
        int age = sc.nextInt();
        System.out.print("Enter your married status (True/False): ");
        boolean married = sc.nextBoolean();
        System.out.print("Enter your salary : ");
        int salary = sc.nextInt();
        _11_static_ex_human hum1 =new _11_static_ex_human(name,age,married,salary);
        hum1.display();
        _11_static_ex_human hum2 =new _11_static_ex_human(name,age,married,salary);
        hum2.display();

        greeting(); //you can not use non-static data in static method
        // you need to write static key word in method


    }
    static void greeting(){  //you can not use non-static data in static method
        // you need to write static key word in method
        System.out.println("hello");
    }
    // this is not dependent on objects
    static void fun(){
//        greeting_1(); you cant use this because it requires an instance
        // but the function you are using it in does not depend on instances

        //you cannot access non-static stuff without referencing their instances in a static context
        // hence, here i am referencing it
        _11_main_static obj = new _11_main_static(); // Now we have obj now we use this method
        obj.greeting_1();
    }
    // we know that something which is not static,belongs to an object
    void greeting_1(){
        fun(); // this works because static method is used in non-static method this works
        System.out.println("greeting 1 method");
    }
}