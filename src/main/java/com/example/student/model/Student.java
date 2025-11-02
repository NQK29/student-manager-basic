package com.example.student.model;

public class Student {
	private Integer id;
	private String name;
	private String email;
	private String className;
	private Double gpa;
	
	public Student() {}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getClassName() {
		return className;
	}
	public void setClassName(String className) {
		this.className = className;
	}
	public Double getGpa() {
		return gpa;
	}
	public void setGpa(Double gpa) {
		this.gpa = gpa;
	}
	public Student(String name, String email, String className, Double gpa ) {
		this.name = name;
		this.email = email;
		this.className = className;
		this.gpa = gpa;
	}
	
	public Student(Integer id, String name, String email, String className, Double gpa) {
		this(name, email, className, gpa);
		this.id = id;
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return String.format("#%s | %-12s | %-24s | %-6 | gpa=%s",
				id == null ? "-" : id.toString(),
				name, email, className, gpa == null ? "null" : String.format("%.2f", gpa));
	}
	
	

}
