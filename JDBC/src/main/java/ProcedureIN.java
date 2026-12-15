
import java.sql.*;

public class ProcedureIN {
    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();

            CallableStatement cs = con.prepareCall(
                "{call get_student(?,?,?)}"
            );

            cs.setInt(1, 101);

            cs.registerOutParameter(2, Types.VARCHAR);
            cs.registerOutParameter(3, Types.NUMERIC);

            cs.execute();

            String name = cs.getString(2);
            double marks = cs.getDouble(3);

            System.out.println("Student Name: " + name);
            System.out.println("Marks: " + marks);

            cs.close();
            con.close();
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
