package Oops.ExceptionHandling._1Fundamentals;

import java.io.IOException;
import java.sql.SQLException;

public class throwswithMultipleExceptions {
    public static void main(String[] args) {
        try {
            processData();
        }catch (IOException e ){
            System.out.println(e.getMessage());
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Program completed");
    }
    public static void processData() throws IOException,SQLException {
        throw new IOException("Input error");
    }
}
