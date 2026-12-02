package Oops.ExceptionHandling._1Fundamentals.ExceptionHierarchy;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class CheckedvsUncheckedExceptions {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            int result = a/b;
            System.out.println(result);
        } catch (ArithmeticException e){
            System.out.println("Cannot divide by zero");
        }
        try{
            FileReader reader=  new FileReader("data.txt");
            System.out.println(reader);
            System.out.println("File opened successfully");
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("File opened failed");
        } catch (IOException e) {
            System.out.println("File operation failed");
        }
        System.out.println("Program finished");
    }
}
