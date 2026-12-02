package Oops.Oops_Inheritance.single_inheritance.Animal;

public class Dog extends Animal {
    String breed;

     Dog(String name,int age,String breed){
        this.name = name;
        this.age = age;
        this.breed = breed;
    }
    public void bark(){
        System.out.println("dog is barking....");
    }
    void AnimalDetails(){
        System.out.println("------ Animal Details ----------");
        System.out.println("NAME OF THE DOG  : "+ name);
        System.out.println("AGE OF THE DOG   : "+age);
        System.out.println("BREED OF THE DOG : " +breed);
        eat();
        bark();
    }
}