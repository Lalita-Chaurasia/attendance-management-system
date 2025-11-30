package com.info.attendance.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import lombok.*;

@Entity
@Table(name = "attendance",
uniqueConstraints = @UniqueConstraint(columnNames = {"student_id", "attendance_date"})) @NoArgsConstructor @AllArgsConstructor @ToString
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id")
    private Student student;
    private String status; // "PRESENT" or "ABSENT"
    
    
    public Attendance() {
    	
    }

    public Attendance(Integer id, Student student, String status, LocalDate attendanceDate) {
		super();
		this.id = id;
		this.student = student;
		this.status = status;
		this.attendanceDate = attendanceDate;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public LocalDate getAttendanceDate() {
		return attendanceDate;
	}

	public void setAttendanceDate(LocalDate attendanceDate) {
		this.attendanceDate = attendanceDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Column(name = "attendance_date", nullable = false)
    private LocalDate attendanceDate;

} 