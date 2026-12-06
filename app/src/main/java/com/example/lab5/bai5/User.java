package com.example.lab5.bai5;

public class User {
    private int id;
    private String name;
    private String role;
    private String email;
    private String phone;
    private String department;
    private String bio;
    private boolean isExpanded;

    public User(int id, String name, String role, String email, String phone, String department, String bio) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.bio = bio;
        this.isExpanded = false;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getDepartment() {
        return department;
    }

    public String getBio() {
        return bio;
    }

    public boolean isExpanded() {
        return isExpanded;
    }

    public void setExpanded(boolean expanded) {
        isExpanded = expanded;
    }
}