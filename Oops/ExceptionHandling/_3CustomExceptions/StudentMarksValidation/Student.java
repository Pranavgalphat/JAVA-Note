package Oops.ExceptionHandling._3CustomExceptions.StudentMarksValidation;

public class Student {
    private double marks;
    public Student(double marks){
        this.marks=marks;
    }
    public void validateMarks(double marks) throws InvalidMarksException {
        if(marks<0 || marks>100){
            throw new InvalidMarksException("Invalid Marks");
        }else System.out.println("Valid marks : "+marks);
    }
}
