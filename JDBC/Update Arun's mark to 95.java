import java.sql.*;

class Main {
    public static void main(String args[]) throws Exception {

        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();

        st.executeUpdate(
            "UPDATE student SET mark=95 WHERE name='Arun'"
        );

        System.out.println("Mark Updated");

        con.close();
    }
}