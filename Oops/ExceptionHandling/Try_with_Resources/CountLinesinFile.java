package Oops.ExceptionHandling.Try_with_Resources;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CountLinesinFile {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\Admin\\OneDrive\\Pictures\\Desktop\\pranavjava\\Oops\\ExceptionHandling\\Try_with_Resources\\input.txt"))){
            String line;
            int count=0;
            while ((line = br.readLine()) != null){
                count++;
            }
            System.out.println("Total lines: " + count);
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
        System.out.println("Program completed");
    }
}
