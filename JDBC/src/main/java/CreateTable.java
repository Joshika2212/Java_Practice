import java.sql.*;

public class CreateTable {
    public static void main(String[] args){
        try{
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            //st.executeQuery("create table student_note(student_id number,note varchar(200))");
            st.executeUpdate("create table student_note(student_id number,note varchar(200))");
            st.close();
            con.close();
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
