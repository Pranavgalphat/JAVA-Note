package Oops.ExceptionHandling._1Fundamentals;

import java.io.IOException;

public class Throws {
    static void readfile() throws IOException {
        throw new IOException("Unable to read file");
    }
    public static void main(String[] args) {
        try {
            readfile();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Program completed");
    }
}
