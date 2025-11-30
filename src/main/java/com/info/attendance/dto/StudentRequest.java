package com.info.attendance.dto;


public class StudentRequest {
    private String name;
    private String rollNumber;
    private String studentClass;
    private String email;
    public StudentRequest() {
    	
    }

    public StudentRequest(String name, String rollNumber, String studentClass, String email) {
		super();
		this.name = name;
		this.rollNumber = rollNumber;
		this.studentClass = studentClass;
		this.email = email;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getRollNumber() {
		return rollNumber;
	}
	public void setRollNumber(String rollNumber) {
		this.rollNumber = rollNumber;
	}
	public String getStudentClass() {
		return studentClass;
	}
	public void setStudentClass(String studentClass) {
		this.studentClass = studentClass;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	}