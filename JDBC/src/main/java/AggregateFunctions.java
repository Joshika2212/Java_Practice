//package JDBC.src.main.java;


import java.sql.*;

public class AggregateFunctions {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT COUNT(*) AS TOTAL, AVG(MARKS) AS AVERAGE, " +
                "MAX(MARKS) AS HIGHEST, MIN(MARKS) AS LOWEST " +
                "FROM JDBC_STUDENTS"
            );

            if (rs.next()) {
                System.out.println("Total: " + rs.getInt("TOTAL"));
                System.out.println("Average: " + rs.getDouble("AVERAGE"));
                System.out.println("Highest: " + rs.getDouble("HIGHEST"));
                System.out.println("Lowest: " + rs.getDouble("LOWEST"));
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
