import java.sql.*;
import java.util.Scanner;

class Main {
    public static void main(String args[]) throws Exception {

        Scanner sc = new Scanner(System.in);

        Connection con = DBConnection.getConnection();

        System.out.println("Enter Student ID:");
        int id = sc.nextInt();

        System.out.println("Enter New Mark:");
        int mark = sc.nextInt();

        String sql = "UPDATE student SET mark=? WHERE id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1,mark);
        ps.setInt(2,id);

        ps.executeUpdate();

        System.out.println("Mark Updated");

        con.close();
    }
}