package Oops.ExceptionHandling.Try_with_Resources;
import java.io.FileReader;
import java.io.IOException;

public class que_3 {
    public static void main(String[] args) {
        try (FileReader reader = new FileReader("input.txt")) {
            int ch, count = 0;
            while ((ch = reader.read()) != -1) {
                count++;
            }

            System.out.println("Total characters: " + count);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Program completed");
    }
}