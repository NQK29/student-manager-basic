package com.example.student.ui;

import com.example.student.util.DbUtil;
import java.sql.*;

public class ConsoleSmokeTest {
    public static void main(String[] args) {
        System.out.println("== Smoke Test SQLite ==");
        System.out.println("Working dir = " + new java.io.File(".").getAbsolutePath());
        System.out.println("DB path    = " + new java.io.File("student.db").getAbsolutePath());

        // 🔴 QUAN TRỌNG: ép tạo bảng trước
        DbUtil.ensureSchema();

        // 1) INSERT
        String insert = "INSERT INTO students(name,email,class_name,gpa) VALUES(?,?,?,?)";
        try (Connection c = DbUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(insert)) {
            ps.setString(1, "Khanh");
            ps.setString(2, "khanh" + System.currentTimeMillis() + "@example.com"); // tránh trùng UNIQUE
            ps.setString(3, "SE01");
            ps.setDouble(4, 3.2);
            ps.executeUpdate();
            System.out.println("Inserted!");
        } catch (SQLException e) {
            System.out.println("Insert error: " + e.getMessage());
        }

        // 2) SELECT
        String select = "SELECT id,name,email,class_name,gpa FROM students ORDER BY id DESC LIMIT 5";
        try (Connection c = DbUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(select);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.printf("#%d | %-10s | %-22s | %-6s | gpa=%.2f%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("class_name"),
                        rs.getDouble("gpa"));
            }
        } catch (SQLException e) {
            System.out.println("Select error: " + e.getMessage());
        }
    }
}
