package com.hostelmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.hostelmanagement.entity.LeaveRequest;
import com.hostelmanagement.entity.LeaveStatus;
import com.hostelmanagement.repository.LeaveRequestRepository;
import com.hostelmanagement.repository.StudentRepository;

@Controller
@RequestMapping("/student/leaves")
public class StudentLeaveController {

    private final StudentRepository studentRepo;
    private final LeaveRequestRepository leaveRepo;

    public StudentLeaveController(
            StudentRepository studentRepo,
            LeaveRequestRepository leaveRepo
    ) {
        this.studentRepo = studentRepo;
        this.leaveRepo = leaveRepo;
    }

    // 🔹 View student leaves
    @GetMapping("/{studentId}")
    public String myLeaves(
            @PathVariable Long studentId,
            Model model
    ) {
        var student = studentRepo.findById(studentId).orElseThrow();
        model.addAttribute("leaves", leaveRepo.findByStudent(student));
        model.addAttribute("studentId", studentId);
        return "student/leaves";
    }

    // 🔹 Leave request form
    @GetMapping("/{studentId}/new")
    public String form(
            @PathVariable Long studentId,
            Model model
    ) {
        model.addAttribute("leave", new LeaveRequest());
        model.addAttribute("studentId", studentId);
        return "student/leave-form";
    }

    // 🔹 Submit leave request
    @PostMapping("/{studentId}")
    public String submit(
            @PathVariable Long studentId,
            @ModelAttribute LeaveRequest leave
    ) {
        var student = studentRepo.findById(studentId).orElseThrow();
        leave.setStudent(student);
        leave.setStatus(LeaveStatus.PENDING);
        leaveRepo.save(leave);

        return "redirect:/student/leaves/" + studentId;
    }
}