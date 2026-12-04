import java.sql.*;

class Main {
    public static void main(String args[]) throws Exception {

        Connection con = DBConnection.getConnection();

        CallableStatement cs =
            con.prepareCall("{CALL updateMarks(?,?)}");

        cs.setInt(1,10);
        cs.setInt(2,95);

        cs.execute();

        System.out.println("Mark Updated");

        con.close();
    }
}