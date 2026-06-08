package com.saniya.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int age;

    private String name;

    private Double marks;

    private String grade;

    private Double attendance;

    private String course;

    private String address;

    private String email;

    private String phone;

    // 🔹 Default Constructor (Required by JPA)
    public Student() {
    }

    // 🔹 Parameterized Constructor
    public Student(int age, String name, Double marks, String grade, Double attendance, String course,
                   String address, String email, String phone) {
        this.age = age;
        this.name = name;
        this.marks = marks;
        this.grade = grade;
        this.attendance = attendance;
        this.course = course;
        this.address = address;
        this.email = email;
        this.phone = phone;
    }

    // 🔹 Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getMarks() {
        return marks;
    }

    public void setMarks(Double marks) {
        this.marks = marks;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public Double getAttendance() {
        return attendance;
    }

    public void setAttendance(Double attendance) {
        this.attendance = attendance;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
