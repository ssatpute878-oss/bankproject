package bank_project;

import java.sql.Connection;

public class TestDB {
    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();
            if (con != null && !con.isClosed()) {
                System.out.println("MySQL Connected Successfully!");
                con.close();
            } else {
                System.out.println("Connection Failed!");
            }
        } catch (Exception e) {
            System.out.println("Error connecting to DB: " + e.getMessage());
            e.printStackTrace();
        }
    }
}