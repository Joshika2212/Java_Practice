import java.sql.*;

public class StudentRecordDemo {

    public static void main(String[] args) throws Exception {

        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM jdbc_students");

        while (rs.next()) {

            StudentRow.Student s = StudentRow.map(rs);

            System.out.println(s);
        }

        con.close();
    }
}