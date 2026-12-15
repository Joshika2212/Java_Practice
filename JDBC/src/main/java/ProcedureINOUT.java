
import java.sql.*;

public class ProcedureINOUT {
    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();

            CallableStatement cs = con.prepareCall(
                "{call increase_marks(?)}"
            );

            cs.setDouble(1, 85);

            cs.registerOutParameter(1, Types.NUMERIC);

            cs.execute();

            double updatedMarks = cs.getDouble(1);

            System.out.println("Original Marks: 85");
            System.out.println("Updated Marks: " + updatedMarks);

            cs.close();
            con.close();
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
