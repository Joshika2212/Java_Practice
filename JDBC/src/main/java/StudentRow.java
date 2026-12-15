import java.sql.*;

public class StudentRow {

    public record Student(
        int id,
        String name,
        String dept,
        int marks,
        String email
    ) {}

    static Student map(ResultSet rs) throws SQLException {
        return new Student(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("dept"),
            rs.getInt("marks"),
            rs.getString("email")
        );
    }
}