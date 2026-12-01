package com.codomaxtask;

public class Student {
    private final int id;
    private final String name;
    private final String email;
    private final String department;
    private final int year;

    public Student(int id, String name, String email, String department, int year) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.year = year;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }
    public int getYear() { return year; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + email + " | " + department + " | " + year;
    }
}
