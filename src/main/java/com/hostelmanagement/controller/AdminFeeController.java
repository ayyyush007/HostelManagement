package com.hostelmanagement.controller;

import com.hostelmanagement.entity.FeePlan;
import com.hostelmanagement.entity.Student;
import com.hostelmanagement.entity.StudentFee;
import com.hostelmanagement.repository.FeePlanRepository;
import com.hostelmanagement.repository.StudentFeeRepository;
import com.hostelmanagement.repository.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/fees")
public class AdminFeeController {

    private final StudentRepository studentRepo;
    private final StudentFeeRepository studentFeeRepo;
    private final FeePlanRepository feePlanRepo;

    public AdminFeeController(StudentRepository studentRepo,
                              StudentFeeRepository studentFeeRepo,
                              FeePlanRepository feePlanRepo) {
        this.studentRepo = studentRepo;
        this.studentFeeRepo = studentFeeRepo;
        this.feePlanRepo = feePlanRepo;
    }

    /* =========================
       FEES PAGE
       ========================= */
    @GetMapping
    public String feesPage(Model model) {
        model.addAttribute("students", studentRepo.findAll());
        model.addAttribute("feePlans", feePlanRepo.findAll());
        return "admin/fees";
    }

    /* =========================
       ASSIGN FEE
       ========================= */
    @PostMapping("/assign")
    public String assignFee(@RequestParam Long studentId,
                            @RequestParam Long feePlanId,
                            @RequestParam double amount,
                            RedirectAttributes redirectAttributes) {

        Student student = studentRepo.findById(studentId).orElseThrow();
        FeePlan feePlan = feePlanRepo.findById(feePlanId).orElseThrow();

        if (studentFeeRepo.existsByStudent(student)) {
            redirectAttributes.addFlashAttribute(
                    "error", "Fee already assigned for this student"
            );
            return "redirect:/admin/fees";
        }

        StudentFee fee = new StudentFee();
        fee.setStudent(student);
        fee.setFeePlan(feePlan); // 🔑 CRITICAL FIX
        fee.setTotalAmount(amount);
        fee.setPaidAmount(0);

        studentFeeRepo.save(fee);

        redirectAttributes.addFlashAttribute(
                "success", "Fee assigned successfully"
        );
        return "redirect:/admin/fees";
    }
}