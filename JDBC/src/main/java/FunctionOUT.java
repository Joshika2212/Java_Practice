
import java.sql.*;

public class FunctionOUT {
    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();

            CallableStatement cs = con.prepareCall(
                "{? = call get_student_name(?,?)}"
            );

            cs.registerOutParameter(1, Types.VARCHAR);

            cs.setInt(2, 102);

            cs.registerOutParameter(3, Types.VARCHAR);

            cs.execute();

            String message = cs.getString(1);
            String name = cs.getString(3);

            System.out.println("Status: " + message);
            System.out.println("Student Name: " + name);

            cs.close();
            con.close();
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
