
import java.sql.*;

public class FunctionIN {
    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();

            CallableStatement cs = con.prepareCall(
                "{? = call get_grade(?)}"
            );

            cs.registerOutParameter(1, Types.VARCHAR);

            cs.setDouble(2, 85);

            cs.execute();

            String grade = cs.getString(1);

            System.out.println("Marks: 85");
            System.out.println("Grade: " + grade);

            cs.close();
            con.close();
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
