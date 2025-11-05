package com.example.student.service;

import com.example.student.dao.*;
import com.example.student.model.Student;
import java.util.*;

public class StudentService {
	private final StudentDao dao;
	
	public StudentService(StudentDao dao) {
		this.dao = dao;
	}
	
	// === CREATE ===
	public int addStudent(String name, String email, String className, Double gpa) {
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException("Tên không được để trống!");
		}
		if (email == null || !email.contains("@")) {
			throw new IllegalArgumentException("Email không hợp lệ!");
		}
		if (gpa != null && (gpa < 0 || gpa > 4)) {
			throw new IllegalArgumentException("GPA phải trong khoảng 0-4!");
		}
		Student s = new Student(name, email, className, gpa);
		return dao.create(s);
	}
	
	// === READ === 
	public List<Student> listAll() {
		return dao.findAll();
	}
	
	public Optional<Student> findById(int id) {
		return dao.findById(id);
	}
	
	// === UPDATE ===
	public boolean updateStudent(int id, String name, String email, String className, Double gpa) {
		Optional<Student> opt = dao.findById(id);
		if (opt.isEmpty()) {
			System.out.println("Không tìm thấy sinh viên có ID " + id); 
			return false;
		}
		Student s = opt.get();
		if (name != null && !name.isBlank()) s.setName(name);
		if (email != null && !email.isBlank()) s.setEmail(email);
		if (className != null) s.setClassName(className);
		if (gpa != null) s.setGpa(gpa);
		return dao.update(s);
	}
	
	// === DELETE ===
	public boolean deleteById(int id) {
		return dao.delete(id);
	}
}
