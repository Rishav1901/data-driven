package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DBUtils {

    private static final String URL =
            "jdbc:mysql://localhost:3306/testdb?useSSL=false&serverTimezone=UTC";

    private static final String USER = "root";
    private static final String PASSWORD = "rishav";

    public static List<String[]> getLoginData() {

        List<String[]> data = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT username,password FROM users")) {

            while (rs.next()) {
                data.add(new String[]{
                        rs.getString("username"),
                        rs.getString("password")
                });
            }

        } catch (Exception e) {
            throw new RuntimeException("DB Error: " + e.getMessage());
        }

        return data;
    }
}