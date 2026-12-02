package Oops.Oops_basic;

public class _11_static_ex_human {
    String name ;
    int age ;
    boolean married;
    int salary;
     static long population;// static data

    static  void message(){
        System.out.println("Hello world");
//        System.out.println(this.age); cant use this over here because it is statc method
//
    }
    public _11_static_ex_human(String name, int age, boolean married, int salary){
         this.name = name;
         this.age = age ;
         this.married = married;
         this.salary = salary;
         _11_static_ex_human.population+=1;// class name is used because it is static data.
        // you also use this key word here but best convention is use class name.
    }
    void display(){
        System.out.println("---Personal detail---");
        System.out.println("Name    : "+name);
        System.out.println("Age     : "+age);
        System.out.println("Married : "+married);
        System.out.println("Salary  : "+salary);
        System.out.println("population : "+population);
    }
}
