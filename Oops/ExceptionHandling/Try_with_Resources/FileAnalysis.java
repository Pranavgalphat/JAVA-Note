package Oops.ExceptionHandling.Try_with_Resources;

import java.io.*;

public class FileAnalysis {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\Admin\\OneDrive\\Pictures\\Desktop\\pranavjava\\Oops\\ExceptionHandling\\Try_with_Resources\\input.txt"))){
            String line;
            int count = 0;

            while ((line = br.readLine()) != null) {
                String[] words = line.trim().split("\\s+");
                if (!line.trim().isEmpty()) {
                    count += words.length;
                }
            }

        System.out.println("Total words: "+count);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Program completed");
    }
}
