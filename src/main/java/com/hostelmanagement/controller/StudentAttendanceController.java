package com.hostelmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.hostelmanagement.repository.AttendanceRepository;
import com.hostelmanagement.repository.StudentRepository;

@Controller
@RequestMapping("/student/attendance")
public class StudentAttendanceController {

    private final StudentRepository studentRepo;
    private final AttendanceRepository attendanceRepo;

    public StudentAttendanceController(
            StudentRepository studentRepo,
            AttendanceRepository attendanceRepo
    ) {
        this.studentRepo = studentRepo;
        this.attendanceRepo = attendanceRepo;
    }

    @GetMapping("/{studentId}")
    public String myAttendance(
            @PathVariable Long studentId,
            Model model
    ) {
        var student = studentRepo.findById(studentId).orElseThrow();
        model.addAttribute("attendance",
                attendanceRepo.findByStudent(student));
        model.addAttribute("studentId", studentId);
        return "student/attendance";
    }
}