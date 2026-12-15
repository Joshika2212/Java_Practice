import java.sql.*;

public class AccountTransaction {
    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            con.setAutoCommit(false);

            try {
                String q1 = "UPDATE accounts SET acc_balance = acc_balance - 1000 WHERE aid = 101";

                String q2 = "INSERT INTO transactions (aid, tr_type, tr_amount) VALUES (101, 'WITHDRAWAL', 1000)";

                Statement st = con.createStatement();

                st.executeUpdate(q1);
                st.executeUpdate(q2);

                con.commit();

                System.out.println("Transaction completed successfully!");

            } catch (SQLException e) {

                con.rollback();

                System.out.println("Transaction failed!");
                System.out.println("All changes rolled back.");
                System.out.println(e.getMessage());
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}