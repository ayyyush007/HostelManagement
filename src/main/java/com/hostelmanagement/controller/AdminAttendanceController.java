package com.hostelmanagement.controller;

import com.hostelmanagement.entity.Attendance;
import com.hostelmanagement.entity.Student;
import com.hostelmanagement.repository.AttendanceRepository;
import com.hostelmanagement.repository.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/admin/attendance")
public class AdminAttendanceController {

    private final AttendanceRepository attendanceRepo;
    private final StudentRepository studentRepo;

    public AdminAttendanceController(AttendanceRepository attendanceRepo,
                                     StudentRepository studentRepo) {
        this.attendanceRepo = attendanceRepo;
        this.studentRepo = studentRepo;
    }

    @GetMapping
    public String page(Model model) {
        model.addAttribute("students", studentRepo.findAll());
        model.addAttribute("attendanceList", attendanceRepo.findAll());
        return "admin/attendance";
    }

    @PostMapping("/save")
    public String markAttendance(@RequestParam Long studentId,
                                 @RequestParam LocalDate date,
                                 @RequestParam boolean present) {

        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Attendance attendance = new Attendance();
        attendance.setStudent(student);
        attendance.setDate(date);
        attendance.setPresent(present);

        attendanceRepo.save(attendance);
        return "redirect:/admin/attendance";
    }
}