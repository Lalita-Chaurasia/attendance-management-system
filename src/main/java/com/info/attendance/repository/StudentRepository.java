package com.info.attendance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.info.attendance.entities.Student;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Integer> {
    Optional<Student> findByRollNumber(String rollNumber);
}