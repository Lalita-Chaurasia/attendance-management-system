package com.info.attendance.service;

import java.util.List;

import com.info.attendance.dto.StudentRequest;
import com.info.attendance.dto.StudentResponse;

public interface StudentService {
    StudentResponse create(StudentRequest req);
    List<StudentResponse> getAll();
    StudentResponse getById(Integer id);
    StudentResponse update(Integer id, StudentRequest req);
    void delete(Integer id);
}