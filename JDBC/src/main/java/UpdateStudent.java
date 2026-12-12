//package JDBC.src.main.java;

import java.sql.*;
import java.util.*;

public class UpdateStudent {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        System.out.print("Enter New Marks: ");
        double marks = sc.nextDouble();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE JDBC_STUDENTS SET MARKS = ? WHERE STUDENT_ID = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, marks);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            System.out.println(rows + " record updated");

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}