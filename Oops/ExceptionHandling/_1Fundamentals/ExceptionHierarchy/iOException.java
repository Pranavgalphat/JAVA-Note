package Oops.ExceptionHandling._1Fundamentals.ExceptionHierarchy;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class iOException {
    public static void main(String[] args) {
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
