import java.sql.*;

class Main {
    public static void main(String args[]) throws Exception {

        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();

        st.executeUpdate("DELETE FROM student WHERE id=3");

        System.out.println("Student Deleted");

        con.close();
    }
}