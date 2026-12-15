

import java.sql.*;
import java.util.*;

public class StudentManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1. Insert Student");
            System.out.println("2. Display Students");
            System.out.println("3. Update Marks");
            System.out.println("4. Delete Student");
            System.out.println("5. Get Student Email");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            try {
                Connection con = DBConnection.getConnection();

                if (choice == 1) {

                    System.out.print("ID: ");
                    int id = sc.nextInt();

                    System.out.print("Name: ");
                    String name = sc.next();

                    System.out.print("Department: ");
                    String dept = sc.next();

                    System.out.print("Marks: ");
                    double marks = sc.nextDouble();

                    System.out.print("Email: ");
                    String email = sc.next();

                    String sql = "INSERT INTO JDBC_STUDENTS VALUES (?, ?, ?, ?, ?)";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, dept);
                    ps.setDouble(4, marks);
                    ps.setString(5, email);

                    ps.executeUpdate();

                    System.out.println("Student Added");

                    ps.close();

                } else if (choice == 2) {

                    Statement st = con.createStatement();

                    ResultSet rs = st.executeQuery(
                        "SELECT * FROM JDBC_STUDENTS"
                    );

                    while (rs.next()) {
                        System.out.println(
                            rs.getInt(1) + " " +
                            rs.getString(2) + " " +
                            rs.getString(3) + " " +
                            rs.getDouble(4) + " " +
                            rs.getString(5)
                        );
                    }

                    rs.close();
                    st.close();

                } else if (choice == 3) {

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter New Marks: ");
                    double marks = sc.nextDouble();

                    PreparedStatement ps = con.prepareStatement(
                        "UPDATE JDBC_STUDENTS SET MARKS = ? WHERE STUDENT_ID = ?"
                    );

                    ps.setDouble(1, marks);
                    ps.setInt(2, id);

                    System.out.println(ps.executeUpdate() + " record updated");

                    ps.close();

                } else if (choice == 4) {

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM JDBC_STUDENTS WHERE STUDENT_ID = ?"
                    );

                    ps.setInt(1, id);

                    System.out.println(ps.executeUpdate() + " record deleted");

                    ps.close();

                } else if(choice == 5){
                    System.out.println("Enter email:");
                    String email = sc.next();

                    //Statement st = con.createStatement();
                    PreparedStatement ps = con.prepareStatement("Select student_id, student_name from jdbc_students where email=?");
                    ps.setString(1,email);
                    ResultSet rs = ps.executeQuery();
                    while(rs.next()){
                        System.out.println("Id: "+ rs.getInt("Student_id")+ " "+ "Name: "+rs.getString("Student_Name"));
                    }
                    ps.close();

                }else if (choice == 6) {

                    con.close();
                    break;

                } else {
                    System.out.println("Invalid Choice");
                }

                con.close();

            } catch (Exception e) {
                System.out.println(e);
            }
        }

        sc.close();
    }
}