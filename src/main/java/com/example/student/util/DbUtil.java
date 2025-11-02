package com.example.student.util;

import java.sql.*;

public class DbUtil {
    // DB file ngay thư mục làm việc
    private static final String URL = "jdbc:sqlite:student.db";

    /** Mỗi lần cần thao tác DB, gọi hàm này để lấy Connection mới */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    /** Gọi 1 lần khi khởi động app để đảm bảo có bảng */
    public static void ensureSchema() {
        try (Connection c = getConnection();
             Statement st = c.createStatement()) {

            // Bật FK 
            st.execute("PRAGMA foreign_keys = ON");

            // Tạo bảng nếu chưa có
            st.executeUpdate("""
                CREATE TABLE IF NOT EXISTS students(
                  id INTEGER PRIMARY KEY AUTOINCREMENT,
                  name TEXT NOT NULL,
                  email TEXT UNIQUE,
                  class_name TEXT,
                  gpa REAL CHECK (gpa >= 0 AND gpa <= 4),
                  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                );
            """);

        } catch (SQLException e) {
            throw new RuntimeException("DB init failed: " + e.getMessage(), e);
        }
    }
}
