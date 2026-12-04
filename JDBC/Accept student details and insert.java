import java.sql.*;
import java.util.Scanner;

class Main {
    public static void main(String args[]) throws Exception {

        Scanner sc = new Scanner(System.in);

        Connection con = DBConnection.getConnection();

        System.out.println("Enter ID:");
        int id = sc.nextInt();

        System.out.println("Enter Name:");
        String name = sc.next();

        System.out.println("Enter Mark:");
        int mark = sc.nextInt();

        System.out.println("Enter City:");
        String city = sc.next();

        String sql = "INSERT INTO student VALUES(?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1,id);
        ps.setString(2,name);
        ps.setInt(3,mark);
        ps.setString(4,city);

        ps.executeUpdate();

        System.out.println("Record Inserted");

        con.close();
    }
}