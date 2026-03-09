package com.hostelmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.hostelmanagement.repository.StudentFeeRepository;
import com.hostelmanagement.repository.StudentRepository;

@Controller
@RequestMapping("/student/fees")
public class StudentFeeController {

    private final StudentRepository studentRepo;
    private final StudentFeeRepository studentFeeRepo;

    public StudentFeeController(
            StudentRepository studentRepo,
            StudentFeeRepository studentFeeRepo
    ) {
        this.studentRepo = studentRepo;
        this.studentFeeRepo = studentFeeRepo;
    }

    @GetMapping("/{studentId}")
    public String myFees(@PathVariable Long studentId, Model model) {
        var student = studentRepo.findById(studentId).orElseThrow();
        model.addAttribute("fees", studentFeeRepo.findByStudent(student));
        return "student/fees";
    }
}