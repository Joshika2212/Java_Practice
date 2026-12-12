//package JDBC.src.main.java;

import java.sql.*;
import java.util.*;

public class DeleteStudent {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM JDBC_STUDENTS WHERE STUDENT_ID = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            System.out.println(rows + " record deleted");

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}