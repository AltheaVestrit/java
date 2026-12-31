package com.danielle;

import java.sql.*;
import java.util.Properties;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        String url = "jdbc:postgresql://localhost:5432/jdbclearning?user=user&password=pass";
        try {
            Connection conn = DriverManager.getConnection(url);
            System.out.println("DB Connection Successfull");

            Statement st = conn.createStatement();
            st.executeUpdate("INSERT INTO studentInfo (sname,sage,scity) VALUES ('John',23,'New York');");
            
            ResultSet rs = st.executeQuery("SELECT * FROM studentinfo;");

            while (rs.next()) {
                System.out.println(rs.getRow());
            }

            rs.close();
            st.close();
            conn.close();
        } catch(Exception e) {
            System.out.println(e);
        }

    }
}
