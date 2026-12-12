//package JDBC.src.main.java;

import java.sql.*;

public class InsertStudent {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            String sql = "INSERT INTO JDBC_STUDENTS VALUES " +
                         "(106, 'Divya', 'CSE', 90, 'divya@gmail.com')";

            int rows = st.executeUpdate(sql);

            System.out.println(rows + " record inserted");

            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}