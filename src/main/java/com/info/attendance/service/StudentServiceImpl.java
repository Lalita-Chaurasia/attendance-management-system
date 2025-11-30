package com.info.attendance.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.info.attendance.dto.StudentRequest;
import com.info.attendance.dto.StudentResponse;
import com.info.attendance.entities.Student;
import com.info.attendance.repository.StudentRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor 
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
	
    public StudentServiceImpl(StudentRepository studentRepo) {
  
        this.studentRepository = studentRepo;
    }

    // --- Helper: Convert Request to Entity
    private Student toEntity(StudentRequest req) {
        Student s = new Student();
        s.setName(req.getName());
        s.setRollNumber(req.getRollNumber());
        s.setStudentClass(req.getStudentClass());
        s.setEmail(req.getEmail());
        return s;
    }

    // --- Helper: Convert Entity to Response DTO
    private StudentResponse toResponse(Student s) {
        StudentResponse res = new StudentResponse();
        res.setId(s.getId());
        res.setName(s.getName());
        res.setRollNumber(s.getRollNumber());
        res.setStudentClass(s.getStudentClass());
        res.setEmail(s.getEmail());
        return res;
    }

    @Override
    public StudentResponse create(StudentRequest req) {
        Student saved = studentRepository.save(toEntity(req));
        return toResponse(saved);
    }

    @Override
    public List<StudentResponse> getAll() {
        return studentRepository.findAll()
                .stream().map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public StudentResponse getById(Integer id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return toResponse(student);
    }

    @Override
    public StudentResponse update(Integer id, StudentRequest req) {
        Student s = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        s.setName(req.getName());
        s.setRollNumber(req.getRollNumber());
        s.setStudentClass(req.getStudentClass());
        s.setEmail(req.getEmail());

        return toResponse(studentRepository.save(s));
    }

    @Override
    public void delete(Integer id) {
        studentRepository.deleteById(id);
    }
}