package com.mycompany.lab211p0021;

import java.util.ArrayList;
import java.util.Collections;

public class Manager {
    // List lưu trữ sinh viên
    private ArrayList<Student> list = new ArrayList<>();

    // 1. CREATE
    public void createStudent() {
        // Vòng lặp để nhập liên tục
        while (true) {
            System.out.println("--- Create Student ---");
            String id = Validation.checkInputString("Enter ID: ");
            
            // Logic: Nếu ID đã tồn tại, nên tự động lấy tên cũ (đỡ phải nhập lại tên khác)
            String name = getStudentNameById(id);
            if (name == null) {
                // Nếu ID chưa có, nhập tên mới
                name = Validation.checkInputString("Enter Student Name: ");
            } else {
                System.out.println("Student found: " + name);
            }

            String semester = Validation.checkInputString("Enter Semester: ");
            String course = Validation.checkInputCourse("Enter Course Name (Java, .Net, C/C++): ");

            // Thêm vào list
            list.add(new Student(id, name, semester, course));
            System.out.println("Add student success.");

            // Kiểm tra số lượng > 10 thì hỏi tiếp tục
            if (list.size() > 10) {
                if (!Validation.checkInputYN("Do you want to continue (Y/N)? ")) {
                    break;
                }
            }
        }
    }

    // Helper: Tìm tên theo ID (nếu sinh viên đã có trong danh sách)
    private String getStudentNameById(String id) {
        for (Student s : list) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s.getStudentName();
            }
        }
        return null;
    }

    // 2. FIND AND SORT
    public void findAndSort() {
        System.out.println("--- Find and Sort ---");
        if (list.isEmpty()) {
            System.err.println("List is empty.");
            return;
        }

        String nameToFind = Validation.checkInputString("Enter name to search: ");
        
        // Sắp xếp danh sách theo tên (dùng compareTo trong class Student)
        Collections.sort(list);

        System.out.printf("%-20s | %-10s | %-10s\n", "Student Name", "Semester", "Course Name");
        // Tìm và in
        for (Student s : list) {
            // Kiểm tra xem tên có chứa từ khóa nhập vào không
            if (s.getStudentName().toLowerCase().contains(nameToFind.toLowerCase())) {
                System.out.printf("%-20s | %-10s | %-10s\n", 
                        s.getStudentName(), s.getSemester(), s.getCourseName());
            }
        }
    }

    // 3. UPDATE / DELETE
    public void updateOrDelete() {
        System.out.println("--- Update / Delete ---");
        if (list.isEmpty()) {
            System.err.println("List is empty.");
            return;
        }

        String id = Validation.checkInputString("Enter ID to find: ");
        
        // Tìm các sinh viên có ID này
        ArrayList<Student> listFound = new ArrayList<>();
        for (Student s : list) {
            if (s.getId().equalsIgnoreCase(id)) {
                listFound.add(s);
            }
        }

        if (listFound.isEmpty()) {
            System.err.println("Student ID not found.");
            return;
        } else {
            System.out.println("Student found: " + listFound.get(0).getStudentName());
        }

        // Hỏi người dùng muốn Update hay Delete
        String choice = Validation.checkInputString("Do you want to update (U) or delete (D)?: ");

        if (choice.equalsIgnoreCase("D")) {
            // Xóa tất cả record của ID này
            list.removeAll(listFound);
            System.out.println("Delete success.");
        } else if (choice.equalsIgnoreCase("U")) {
            // Update: Cho nhập lại dữ liệu
            String newName = Validation.checkInputString("Enter new Name: ");
            String newId = Validation.checkInputString("Enter new ID: ");
            String newSemester = Validation.checkInputString("Enter new Semester: ");
            String newCourse = Validation.checkInputCourse("Enter new Course: ");

            // Cập nhật cho record tìm thấy đầu tiên (đơn giản hóa cho bài basic)
            // Hoặc cập nhật tất cả record cùng ID (nâng cao hơn)
            // Ở đây mình cập nhật record đầu tiên tìm thấy để đơn giản logic cho người mới
            Student s = listFound.get(0); 
            s.setId(newId);
            s.setStudentName(newName);
            s.setSemester(newSemester);
            s.setCourseName(newCourse);
            System.out.println("Update success.");
        } else {
            System.err.println("Please input U or D.");
        }
    }

    // 4. REPORT
    public void report() {
        System.out.println("--- Report ---");
        if (list.isEmpty()) {
            System.err.println("List is empty.");
            return;
        }

        // Logic báo cáo: Tên Sinh Viên | Tên Môn | Số Lượng khóa học
        // Dùng 1 list tạm để lưu những người đã kiểm tra rồi, tránh in trùng lặp
        ArrayList<String> checked = new ArrayList<>();

        for (Student s1 : list) {
            String key = s1.getId() + "#" + s1.getCourseName(); // Tạo key: ID + Môn

            // Nếu chưa kiểm tra key này thì mới đếm
            if (!checked.contains(key)) {
                int total = 0;
                // Đếm số lần xuất hiện của (ID + Môn) trong list gốc
                for (Student s2 : list) {
                    if (s1.getId().equalsIgnoreCase(s2.getId()) && 
                        s1.getCourseName().equalsIgnoreCase(s2.getCourseName())) {
                        total++;
                    }
                }
                
                // In kết quả
                System.out.printf("%-20s | %-10s | %-5d\n", s1.getStudentName(), s1.getCourseName(), total);
                
                // Đánh dấu đã kiểm tra
                checked.add(key);
            }
        }
    }
}