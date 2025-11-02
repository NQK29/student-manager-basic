package com.example.student.dao;

import com.example.student.model.Student;
import com.example.student.util.DbUtil;

import java.sql.*;
import java.util.*;

import org.sqlite.core.DB;

public class JdbcStudentDao implements StudentDao{
	
	private Student map(ResultSet rs) throws SQLException {
		Student s = new Student();
		s.setId(rs.getInt("id"));
		s.setName(rs.getString("name"));
		s.setEmail(rs.getString("email"));
		s.setClassName(rs.getString("class_name"));
		double g = rs.getDouble("gpa");
		s.setGpa(rs.wasNull() ? null : g); return s;
	}

	@Override
	public int create(Student s) {
		// TODO Auto-generated method stub
		String sql ="INSERT INTO students(name,email,class_name,gpa) VALUES(?,?,?,?)" ;
		try(Connection c = DbUtil.getConnection();
			PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, s.getName());
			ps.setString(2, s.getEmail());
			ps.setString(3, s.getClassName());
			if (s.getGpa() == null) ps.setNull(4, Types.REAL); else ps.setDouble(4, s.getGpa());
			ps.executeUpdate();
			try (ResultSet keys = ps.getGeneratedKeys()) {
				if (keys.next()) return keys.getInt(1);
			}
			return -1;
		} catch(SQLException e) {
			throw new RuntimeException("Create failed: " + e.getMessage());
		}
	}

	@Override
	public Optional<Student> findById(int id) {
		// TODO Auto-generated method stub
		String sql = "SELECT id,name,email,class_name,gpa FROM students WHERE id=?";
		try (Connection c = DbUtil.getConnection();
			 PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() ? Optional.of(map(rs)) : Optional.empty();
			}
		} catch (SQLException e) {
			throw new RuntimeException("FindById failed: " + e.getMessage(), e);
		}
	}

	@Override
	public List<Student> findAll() {
		// TODO Auto-generated method stub
		String sql = "SELECT id,name,email,class_name,gpa FROM students ORDER BY id DESC";
		List<Student> list = new ArrayList<>();
		try (Connection c = DbUtil.getConnection();
			 PreparedStatement ps = c.prepareStatement(sql);
			 ResultSet rs = ps.executeQuery()) {
			while (rs.next()) list.add(map(rs));
			return list;
		} catch (SQLException e) {
			throw new RuntimeException("FindAll failed: " + e.getMessage(),e);
		}
	}

	@Override
	public boolean update(Student s) {
		// TODO Auto-generated method stub
		String sql = "UPDATE students SET name=?,email=?,class_name=?,gpa=? WHERE id=?";
		try (Connection c = DbUtil.getConnection();
			 PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, s.getName());
			ps.setString(2, s.getEmail());
			ps.setString(3, s.getClassName());
			if (s.getGpa() == null) ps.setNull(4, Types.REAL); else ps.setDouble(4, s.getGpa());
			ps.setInt(5, s.getId());
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			throw new RuntimeException("Update failed: " + e.getMessage(),e);
		}
	}

	@Override
	public boolean delete(int id) {
		// TODO Auto-generated method stub
		String sql = "DELETE FROM students WHERE id=?";
		try (Connection c = DbUtil.getConnection();
			 PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setInt(1, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			throw new RuntimeException("Delete failed: " + e.getMessage(),e);
		}
	}
	
	
}
