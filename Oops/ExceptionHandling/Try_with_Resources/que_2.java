package Oops.ExceptionHandling.Try_with_Resources;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class que_2 {
    public static void main(String[] args) {
        try(FileReader reader = new FileReader("C:\\Users\\Admin\\OneDrive\\Pictures\\Desktop\\pranavjava\\Oops\\ExceptionHandling\\Try_with_Resources\\input.txt");
            FileWriter writer = new FileWriter("output.txt")){
            int ch;
            while ((ch = reader.read()) != -1) {
                writer.write(ch);
            }
            System.out.println("File copied successfully");
        }catch (IOException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Program completed");
    }
}
