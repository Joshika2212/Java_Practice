import java.sql.*;
import java.util.*;

public class SortStudents {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DBConnection.getConnection();

            System.out.println("Enter column to sort (SID, NAME, EMAIL, AGE, CGPA, DEPT_ID):");
            String column = sc.nextLine().toUpperCase();

            System.out.println("Enter order (ASC/DESC):");
            String order = sc.nextLine().toUpperCase();

            List<String> allowedColumns = Arrays.asList(
                "SID", "NAME", "EMAIL", "AGE", "CGPA", "DEPT_ID"
            );

            if (!allowedColumns.contains(column)) {
                System.out.println("Invalid column name");
                return;
            }

            if (!order.equals("ASC") && !order.equals("DESC")) {
                System.out.println("Invalid sorting order");
                return;
            }

            String sql = "SELECT * FROM STUDENT ORDER BY " + column + " " + order;

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("SID\tNAME\tEMAIL\tAGE\tCGPA\tDEPT_ID");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("SID") + "\t" +
                    rs.getString("NAME") + "\t" +
                    rs.getString("EMAIL") + "\t" +
                    rs.getInt("AGE") + "\t" +
                    rs.getDouble("CGPA") + "\t" +
                    rs.getInt("DEPT_ID")
                );
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}

