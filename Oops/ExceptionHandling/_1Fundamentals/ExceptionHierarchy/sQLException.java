package Oops.ExceptionHandling._1Fundamentals.ExceptionHierarchy;
import java.sql.SQLException;

public class sQLException {
    static void connectDatabase() throws SQLException{
        throw new SQLException("Unable to connect to database");
    }

    public static void main(String[] args) {
        try {
            connectDatabase();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Program completed");
    }
}
