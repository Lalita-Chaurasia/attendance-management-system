package com.info.attendance.dto;

//import lombok.*;
import java.time.LocalDate;

public class AttendanceRequest {
    private Integer studentId;
    private LocalDate date;
    private String status; // PRESENT / ABSENT
	public Integer getStudentId() {
		return studentId;
	}
	public void setStudentId(Integer studentId) {
		this.studentId = studentId;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
    
}