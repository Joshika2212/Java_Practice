//package JDBC.src.main.java;

import java.sql.*;

public class DisplayStudents {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM JDBC_STUDENTS"
            );

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("STUDENT_ID"));
                System.out.println("Name: " + rs.getString("STUDENT_NAME"));
                System.out.println("Department: " + rs.getString("DEPARTMENT"));
                System.out.println("Marks: " + rs.getDouble("MARKS"));
                System.out.println("Email: " + rs.getString("EMAIL"));

                System.out.println("--------------------");
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}