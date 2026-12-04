import java.sql.*;

class Main {
    public static void main(String args[]) throws Exception {

        Connection con = DBConnection.getConnection();

        con.setAutoCommit(false);

        Statement st = con.createStatement();

        st.executeUpdate(
            "INSERT INTO student VALUES(11,'Arun',85,'Chennai')"
        );

        st.executeUpdate(
            "INSERT INTO student VALUES(12,'Kumar',90,'Madurai')"
        );

        con.commit();

        System.out.println("Two Records Inserted Successfully");

        con.close();
    }
}