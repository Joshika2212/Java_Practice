

import java.sql.*;
import java.util.*;

public class SearchStudent {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM JDBC_STUDENTS WHERE STUDENT_ID = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Name: " + rs.getString("STUDENT_NAME"));
                System.out.println("Department: " + rs.getString("DEPARTMENT"));
                System.out.println("Marks: " + rs.getDouble("MARKS"));
            } else {
                System.out.println("Student Not Found");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}