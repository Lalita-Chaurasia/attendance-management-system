package com.info.attendance.controllers;

import org.springframework.web.bind.annotation.*;

import com.info.attendance.dto.AttendanceRequest;
import com.info.attendance.dto.AttendanceResponse;
import com.info.attendance.service.AttendanceService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping("/mark")
    public AttendanceResponse mark(@RequestBody AttendanceRequest req) {
        return attendanceService.mark(req);
    }

    @GetMapping("/student/{id}")
    public List<AttendanceResponse> getByStudent(@PathVariable Integer id) {
        return attendanceService.getByStudent(id);
    }

    @GetMapping("/date/{date}")
    public List<AttendanceResponse> getByDate(@PathVariable LocalDate date) {
        return attendanceService.getByDate(date);
    }

    @GetMapping("/percentage/{id}/{year}/{month}")
    public double getPercentage(@PathVariable Integer id,
                                @PathVariable int year,
                                @PathVariable int month) {
        return attendanceService.getMonthlyPercentage(id, year, month);
    }
}