
import java.sql.*;

public class InsertBatch {
    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            st.addBatch("INSERT INTO student VALUES(103,'abc','abc@gmail.com',22,5.4,10)");

            st.addBatch("INSERT INTO student VALUES(104,'xyz','xyz@gmail.com',23,6.6,20)");

            int[] result = st.executeBatch();

            System.out.println("Rows inserted: " + result.length);

            con.commit();

            st.close();
            con.close();
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
