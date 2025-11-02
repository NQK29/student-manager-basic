package com.example.student.dao;

import com.example.student.model.Student;
import java.util.*;

public interface StudentDao {
	int create(Student s);
	Optional<Student> findById(int id);
	List<Student> findAll();
	boolean update(Student s);
	boolean delete(int id);
}
