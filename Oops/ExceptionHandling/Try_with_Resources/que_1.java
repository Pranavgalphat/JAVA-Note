package Oops.ExceptionHandling.Try_with_Resources;

import java.io.FileWriter;
import java.io.IOException;

public class que_1 {
    public static void main(String[] args) {
        try (FileWriter writer = new FileWriter("java.txt")) {
            writer.write("Learning Java Exception Handling");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("File operation completed");
    }
}
