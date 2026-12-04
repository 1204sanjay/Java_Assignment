
import java.sql.*;


class Main {
    public static void main(String args[]) throws Exception {

        Connection con = DBConnection.getConnection();

        CallableStatement cs =
            con.prepareCall("{CALL insertStudent(?,?,?,?)}");

        cs.setInt(1,10);
        cs.setString(2,"Sanjay");
        cs.setInt(3,90);
        cs.setString(4,"Chennai");

        cs.execute();

        System.out.println("Student Inserted");

        con.close();
    }
}