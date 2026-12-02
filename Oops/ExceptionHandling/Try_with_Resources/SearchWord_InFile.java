package Oops.ExceptionHandling.Try_with_Resources;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SearchWord_InFile {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader("C:\\Users\\Admin\\OneDrive\\Pictures\\Desktop\\pranavjava\\Oops\\ExceptionHandling\\Try_with_Resources\\input.txt"))) {
            String line;
            int count =0;
            while ((line=reader.readLine())!=null) {
                if (line.contains("java")) {
                    count++;
                }
            }
            System.out.println("Total Word In a File : "+count);
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
        System.out.println("Program completed");
    }
}
