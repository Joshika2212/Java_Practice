import java.sql.*;

public class EmployeeSalaryUpdate {
    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            con.setAutoCommit(false);

            try {
                Statement st = con.createStatement();

                String q1 = "UPDATE employees SET salary = salary + 5000 WHERE emp_id = 101";
                String q2 = "UPDATE employees SET salary = salary + 3000 WHERE emp_id = 102";

                st.executeUpdate(q1);
                st.executeUpdate(q2);

                con.commit();

                System.out.println("Both salary updates completed successfully!");

            } catch (SQLException e) {

                con.rollback();

                System.out.println("Error occurred. All changes rolled back.");
                System.out.println(e.getMessage());
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}