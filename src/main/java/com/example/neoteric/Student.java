package com.example.neoteric;


public class Student {

    private String firstName;
    private String lastName;
    private String email;
    private String course;
    private String aadhaarNumber;

    public Student() {}

    public Student(String firstName, String lastName, String course,String email, String aadhaarNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.course = course;
        this.email = email;
        this.aadhaarNumber = aadhaarNumber;
    }

    // Getters and Setters
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public String getAadhaarNumber() { return aadhaarNumber; }
    public void setAadhaarNumber(String aadhaarNumber) { this.aadhaarNumber = aadhaarNumber; }
}