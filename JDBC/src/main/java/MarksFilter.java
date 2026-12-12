//package JDBC.src.main.java;


import java.sql.*;
import java.util.*;

public class MarksFilter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Minimum Marks: ");
        double marks = sc.nextDouble();

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM JDBC_STUDENTS WHERE MARKS > ?"
            );

            ps.setDouble(1, marks);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getString("STUDENT_NAME") + " - " +
                    rs.getDouble("MARKS")
                );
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
