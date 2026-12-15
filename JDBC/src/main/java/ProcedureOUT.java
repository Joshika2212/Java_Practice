
import java.sql.*;

public class ProcedureOUT {
    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();

            CallableStatement cs = con.prepareCall(
                "{call get_student_count(?)}"
            );

            cs.registerOutParameter(1, Types.INTEGER);

            cs.execute();

            int count = cs.getInt(1);

            System.out.println("Total Students: " + count);

            cs.close();
            con.close();
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
