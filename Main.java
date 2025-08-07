import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main 
{
    private static final String DB_URL = "jdbc:mysql://localhost:3306/mec";
    private static final String USER = "root";
    private static final String PASS = "root";

    public static void main(String[] args){
        String insertsql = "INSERT INTO employee (name, salary) VALUES (?, ?)";
        String selectsql = "SELECT id, name, salary FROM employee";
        try (
            Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
            PreparedStatement insertstmt = conn.prepareStatement(insertsql);
        ) {
            System.out.println("---executing insert statement---");
            insertstmt.setString(1, "John Doe");
            insertstmt.setDouble(2, 50000.0);
            int rowsInserted = insertstmt.executeUpdate();
            System.out.println(rowsInserted + " row(s) inserted successfully.");
            insertstmt.setString(1, "Jane Smith");
            insertstmt.setDouble(2, 60000.0);
            rowsInserted = insertstmt.executeUpdate();
            System.out.println(rowsInserted + " row(s) inserted successfully.");

            System.out.println("---executing select operation---");
            try (
                PreparedStatement selectStmt = conn.prepareStatement(selectsql);
                ResultSet resultSet = selectStmt.executeQuery();
            ) {
                System.out.println("employee data");
                System.out.println("-----------------");
                while (resultSet.next()) {
                    int id = resultSet.getInt("id");
                    String name = resultSet.getString("name");
                    double salary = resultSet.getDouble("salary");
                    System.out.printf("ID:%d, Name: %s, Salary: $%.2f%n", id, name, salary);
                }
            }
        } catch (SQLException e) {
            System.err.println("SQL Exception occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
