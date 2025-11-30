package com.info.attendance.service;

import java.time.LocalDate;
import java.util.List;

import com.info.attendance.dto.AttendanceRequest;
import com.info.attendance.dto.AttendanceResponse;

public interface AttendanceService {
    AttendanceResponse mark(AttendanceRequest req);
    List<AttendanceResponse> getByStudent(Integer studentId);
    List<AttendanceResponse> getByDate(LocalDate date);
    double getMonthlyPercentage(Integer studentId, int year, int month);
}