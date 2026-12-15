
import java.sql.*;

public class FunctionINOUT {
    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();

            CallableStatement cs = con.prepareCall(
                "{? = call update_marks(?)}"
            );

            cs.registerOutParameter(1, Types.VARCHAR);

            cs.setDouble(2, 85);

            cs.registerOutParameter(2, Types.NUMERIC);

            cs.execute();

            String grade = cs.getString(1);
            double updatedMarks = cs.getDouble(2);

            System.out.println("Original Marks: 85");
            System.out.println("Updated Marks: " + updatedMarks);
            System.out.println("Grade: " + grade);

            cs.close();
            con.close();
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
