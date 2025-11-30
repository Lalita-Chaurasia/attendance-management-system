package com.info.attendance.service;

import org.springframework.stereotype.Service;

import com.info.attendance.dto.AttendanceRequest;
import com.info.attendance.dto.AttendanceResponse;
import com.info.attendance.entities.Attendance;
import com.info.attendance.entities.Student;
import com.info.attendance.exception.ResourceNotFoundException;
import com.info.attendance.repository.AttendanceRepository;
import com.info.attendance.repository.StudentRepository;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepo;
    private final StudentRepository studentRepo;

    public AttendanceServiceImpl(AttendanceRepository attendanceRepo, StudentRepository studentRepo) {
        this.attendanceRepo = attendanceRepo;
        this.studentRepo = studentRepo;
    }

    // ------------------ Helper: Entity to Response ------------------
    private AttendanceResponse toResponse(Attendance a) {
        AttendanceResponse res = new AttendanceResponse();
        res.setId(a.getId());
        res.setDate(a.getAttendanceDate());
        res.setStatus(a.getStatus());
        res.setStudentId(a.getStudent().getId());
        res.setStudentName(a.getStudent().getName());
        return res;
    }

    // ------------------ Mark Attendance ------------------
    @Override
    public AttendanceResponse mark(AttendanceRequest req) {

        Student s = studentRepo.findById(req.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        if (attendanceRepo.existsByStudentAndAttendanceDate(s, req.getDate())) {
            throw new RuntimeException("Attendance already marked for this date");
        }

        Attendance a = new Attendance();
        a.setAttendanceDate(req.getDate());
        a.setStatus(req.getStatus());
        a.setStudent(s);

        Attendance saved = attendanceRepo.save(a);
        return toResponse(saved);
    }

    // ------------------ By Student ------------------
    @Override
    public List<AttendanceResponse> getByStudent(Integer studentId) {
        Student s = studentRepo.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        return attendanceRepo.findByStudent(s)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ------------------ By Date ------------------
    @Override
    public List<AttendanceResponse> getByDate(LocalDate date) {
        return attendanceRepo.findByAttendanceDate(date)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ------------------ Monthly Percentage ------------------
    @Override
    public double getMonthlyPercentage(Integer studentId, int year, int month) {
        Student s = studentRepo.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        YearMonth ym = YearMonth.of(year, month);
        LocalDate start = ym.atDay(1);
        LocalDate end = ym.atEndOfMonth();

        long total = attendanceRepo.countByStudentAndAttendanceDateBetween(s, start, end);
        if (total == 0) return 0;

        long present = attendanceRepo.countByStudentAndAttendanceDateBetweenAndStatus(
                s, start, end, "PRESENT"
        );

        return (present * 100.0) / total;
    }
}