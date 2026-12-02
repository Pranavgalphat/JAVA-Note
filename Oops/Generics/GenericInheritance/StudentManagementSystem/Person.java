package Oops.Generics.GenericInheritance.StudentManagementSystem;

public class Person<T>{
    private T id;
   private String name;
    public Person(T id,String name){
        this.id =id;
        this.name=name;
    }
    public void displayPerson(){
        System.out.println("ID   : "+id);
        System.out.println("Name : "+name);
    }
}
