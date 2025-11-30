package com.info.attendance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.info.attendance.entities.Attendance;
import com.info.attendance.entities.Student;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Integer> {
    List<Attendance> findByStudent(Student student);
    List<Attendance> findByAttendanceDate(LocalDate date);
    boolean existsByStudentAndAttendanceDate(Student student, LocalDate date);
    long countByStudentAndAttendanceDateBetween(Student student, LocalDate start, LocalDate end);
    long countByStudentAndAttendanceDateBetweenAndStatus(Student student, LocalDate start, LocalDate end, String status);
}