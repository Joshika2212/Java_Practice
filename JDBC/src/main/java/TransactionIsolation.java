import java.sql.*;

public class TransactionIsolation {
    public static void main(String[] args) {

        try {
            Connection con1 = DBConnection.getConnection();
            Connection con2 = DBConnection.getConnection();

            con1.setAutoCommit(false);
            con2.setAutoCommit(false);

            con2.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);

            try {
                Statement st1 = con1.createStatement();
                Statement st2 = con2.createStatement();

                st1.executeUpdate(
                    "UPDATE accounts SET acc_balance = 5000 WHERE acc_id = 101"
                );

                System.out.println("T1: Balance updated but not committed.");

                ResultSet rs = st2.executeQuery(
                    "SELECT acc_balance FROM accounts WHERE acc_id = 101"
                );

                if (rs.next()) {
                    System.out.println("T2: Balance read = " + rs.getDouble("acc_balance"));
                }

                con1.commit();
                con2.commit();

            } catch (Exception e) {
                con1.rollback();
                con2.rollback();
                System.out.println(e.getMessage());
            }

            con1.close();
            con2.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}