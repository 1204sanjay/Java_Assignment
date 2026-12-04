import java.sql.*;

class Main {
    public static void main(String args[]) throws Exception {

        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM student");

        while(rs.next()) {

            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Mark: " + rs.getInt("mark"));
            System.out.println("City: " + rs.getString("city"));

            System.out.println();
        }

        con.close();
    }
}