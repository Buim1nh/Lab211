package com.mycompany.lab211p0021;

public class Student implements Comparable<Student> {
    private String id;
    private String studentName;
    private String semester;
    private String courseName;

    public Student() {
    }

    public Student(String id, String studentName, String semester, String courseName) {
        this.id = id;
        this.studentName = studentName;
        this.semester = semester;
        this.courseName = courseName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    // Dùng để so sánh tên khi sắp xếp (Sort)
    @Override
    public int compareTo(Student other) {
        return this.studentName.compareTo(other.studentName);
    }

    public void print() {
        System.out.printf("%-10s | %-20s | %-10s | %-10s\n", id, studentName, semester, courseName);
    }
}