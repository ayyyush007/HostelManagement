package com.hostelmanagement.controller;

import com.hostelmanagement.entity.LeaveStatus;
import com.hostelmanagement.repository.LeaveRequestRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/leaves")
public class AdminLeaveController {

    private final LeaveRequestRepository leaveRepo;

    public AdminLeaveController(LeaveRequestRepository leaveRepo) {
        this.leaveRepo = leaveRepo;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("leaves", leaveRepo.findAll());
        model.addAttribute("statuses", LeaveStatus.values());
        return "admin/leaves";
    }

    @PostMapping("/{id}/status")
    public String update(@PathVariable Long id,
                         @RequestParam LeaveStatus status) {
        var leave = leaveRepo.findById(id).orElseThrow();
        leave.setStatus(status);
        leaveRepo.save(leave);
        return "redirect:/admin/leaves";
    }
}