package Oops.Generics.GenericInheritance.StudentManagementSystem;

public class Student<T> extends Person<T> {
    private String course ;

    public Student(T id, String name, String course) {
        super(id, name);
        this.course=course;
    }
   public void displayStudent(){
      super.displayPerson();
       System.out.println("Course : "+course);
   }
}
