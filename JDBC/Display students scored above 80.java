import java.sql.*;

class Main {
    public static void main(String args[]) throws Exception {

        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(
            "SELECT * FROM student WHERE mark > 80"
        );

        while(rs.next()) {

            System.out.println(rs.getInt("id"));
            System.out.println(rs.getString("name"));
            System.out.println(rs.getInt("mark"));
            System.out.println(rs.getString("city"));
        }

        con.close();
    }
}