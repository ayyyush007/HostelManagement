package com.hostelmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.hostelmanagement.entity.Complaint;
import com.hostelmanagement.repository.ComplaintRepository;
import com.hostelmanagement.repository.StudentRepository;

@Controller
@RequestMapping("/student/complaints")
public class StudentComplaintController {

    private final StudentRepository studentRepo;
    private final ComplaintRepository complaintRepo;

    public StudentComplaintController(
            StudentRepository studentRepo,
            ComplaintRepository complaintRepo
    ) {
        this.studentRepo = studentRepo;
        this.complaintRepo = complaintRepo;
    }

    // 🔹 View all complaints of a student
    @GetMapping("/{studentId}")
    public String myComplaints(
            @PathVariable Long studentId,
            Model model
    ) {
        var student = studentRepo.findById(studentId).orElseThrow();
        model.addAttribute("complaints", complaintRepo.findByStudent(student));
        model.addAttribute("studentId", studentId);
        return "student/complaints";
    }

    // 🔹 Show new complaint form
    @GetMapping("/{studentId}/new")
    public String newComplaint(
            @PathVariable Long studentId,
            Model model
    ) {
        model.addAttribute("complaint", new Complaint());
        model.addAttribute("studentId", studentId);
        return "student/complaint-form";
    }

    // 🔹 Save complaint
    @PostMapping("/{studentId}")
    public String saveComplaint(
            @PathVariable Long studentId,
            @ModelAttribute Complaint complaint
    ) {
        var student = studentRepo.findById(studentId).orElseThrow();
        complaint.setStudent(student);
        complaintRepo.save(complaint);
        return "redirect:/student/complaints/" + studentId;
    }
}