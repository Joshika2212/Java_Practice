//package JDBC.src.main.java;


import java.sql.*;
import java.util.*;

public class DepartmentSearch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM JDBC_STUDENTS WHERE DEPARTMENT = ?"
            );

            ps.setString(1, dept);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt("STUDENT_ID") + " " +
                    rs.getString("STUDENT_NAME")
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
