//package JDBC.src.main.java;

import java.sql.*;


public class connectiontest {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            System.out.println("Database Connected Successfully!");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}