package com.hostelmanagement.service;

import com.hostelmanagement.entity.FeePlan;
import com.hostelmanagement.entity.Student;
import com.hostelmanagement.repository.FeePlanRepository;
import com.hostelmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class FeeService {

    private final FeePlanRepository feeRepo;
    private final StudentRepository studentRepo;

    public FeeService(FeePlanRepository feeRepo,
                      StudentRepository studentRepo) {
        this.feeRepo = feeRepo;
        this.studentRepo = studentRepo;
    }

    /* =========================
       ASSIGN FEE (SAFE)
       ========================= */
    public boolean assignFee(Long studentId, String month, double amount) {

        Student student = studentRepo.findById(studentId).orElseThrow();

        // ✅ already assigned → return false (DO NOT CRASH)
        if (feeRepo.existsByStudentAndMonth(student, month)) {
            return false;
        }

        FeePlan fee = new FeePlan();
        fee.setStudent(student);
        fee.setMonth(month);
        fee.setAmount(amount);
        fee.setPaid(false);
        fee.setAssignedDate(LocalDate.now()); // only if field exists

        feeRepo.save(fee);
        return true;
    }

    /* MARK PAID */
    public void markPaid(Long feeId) {
        FeePlan fee = feeRepo.findById(feeId).orElseThrow();
        fee.setPaid(true);
        fee.setPaidDate(LocalDate.now());
        feeRepo.save(fee);
    }

    /* GET STUDENT FEES */
    public List<FeePlan> getStudentFees(Long studentId) {
        Student student = studentRepo.findById(studentId).orElseThrow();
        return feeRepo.findByStudent(student);
    }
}