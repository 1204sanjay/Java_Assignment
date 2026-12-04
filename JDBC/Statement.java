import java.sql.*;

class Main {
    public static void main(String args[]) throws Exception {

        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();

        String sql = "INSERT INTO student VALUES(1,'Arun',85,'Chennai')";

        int result = st.executeUpdate(sql);

        System.out.println("Record Inserted Successfully");

        con.close();
    }
}