package com.example.student.ui;


import java.util.List;
import java.util.Scanner;

import com.example.student.dao.*;
import com.example.student.model.Student;
import com.example.student.service.StudentService;
import com.example.student.util.DbUtil;

public class ConsoleApp {
	private final StudentService service;
	private final Scanner sc = new Scanner(System.in);
	
	public ConsoleApp(StudentService service) {
		this.service = service;
	}
	
	public void run() {
		DbUtil.ensureSchema();
		while(true) {
			System.out.println("\n=== Student Manager ===");
			System.out.println("1. Thêm sinh viên");
			System.out.println("2. Xem danh sách");
			System.out.println("3. Tìm theo ID");
			System.out.println("4. Cập nhật");
			System.out.println("5. Xóa");
			System.out.println("0. Thoát");
			System.out.print("Chọn:");
			
			String choice = sc.nextLine().trim();
			switch (choice) {
				case "1" -> add();
				case "2" -> list();
				case "3" -> find();
				case "4" -> update();
				case "5" -> delete();
				case "0" -> {
					System.out.println("Tạm biệt!"); return;
				}
				default -> System.out.println("Lựa chọn không hợp lệ!");
			}
		}
	}
	
	private void add() {
		try {
			System.out.print("Tên: ");
			String name = sc.nextLine();
			System.out.print("Email: ");
			String email = sc.nextLine();
			System.out.print("Lớp: ");
			String className = sc.nextLine();
			System.out.print("Gpa: ");
			Double gpa = Double.parseDouble(sc.nextLine());
			
			int id = service.addStudent(name, email, className, gpa);
			System.out.println("Thêm sinh viên thành công! ID = " + id);
		} catch (Exception e) {
			System.out.println("Lỗi: " + e.getMessage());
		}
	}
	
    private void list() {
        List<Student> list = service.listAll();
        if (list.isEmpty()) System.out.println("Danh sách trống!");
        else list.forEach(System.out::println);
    }
	
	private void find() {
		System.out.print("Nhập id: ");
		int id = Integer.parseInt(sc.nextLine());
				service.findById(id).ifPresentOrElse(s -> System.out.println("Tìm thấy: " + s),	() -> System.out.println("Không có sinh viên nào có id đó!"));
	}
	
	private void update() {
		System.out.print("Nhập id: ");
		int id = Integer.parseInt(sc.nextLine());
		System.out.print("Tên mới (bỏ trống nếu không đổi): ");
		String name = sc.nextLine();
		System.out.print("Email mới (bỏ trống nếu không đổi): ");
		String email = sc.nextLine();
		System.out.print("Lớp mới (bỏ trống nếu không đổi): ");
		String className = sc.nextLine();
		System.out.print("Gpa mới (bỏ trống nếu không đổi): ");
		String gpaStr = sc.nextLine();
		Double gpa = gpaStr.isBlank() ? null : Double.parseDouble(gpaStr);
		
		boolean ok = service.updateStudent(id, name, email, className, gpa);
		System.out.println(ok ? "Cập nhật thành công!" : "Không thể cập nhật!"); 
	}
	
	public void delete() {
		System.out.print("Nhập id cần xóa: ");
		int id = Integer.parseInt(sc.nextLine());
		boolean ok = service.deleteById(id);
		System.out.println(ok ? "Đã xóa!" : "Không tìm thấy ID!");
	}
	
	public static void main(String[] args) {
		JdbcStudentDao dao = new JdbcStudentDao();
		StudentService service = new StudentService(dao);
		new ConsoleApp(service).run();
	}
}
