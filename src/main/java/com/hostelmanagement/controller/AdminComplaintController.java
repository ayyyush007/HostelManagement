package com.hostelmanagement.controller;

import com.hostelmanagement.entity.ComplaintStatus;
import com.hostelmanagement.repository.ComplaintRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/complaints")
public class AdminComplaintController {

    private final ComplaintRepository complaintRepo;

    public AdminComplaintController(ComplaintRepository complaintRepo) {
        this.complaintRepo = complaintRepo;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("complaints", complaintRepo.findAll());
        model.addAttribute("statuses", ComplaintStatus.values());
        return "admin/complaints";
    }

    @PostMapping("/{id}/status")
    public String updateStatus(
            @PathVariable Long id,
            @RequestParam ComplaintStatus status
    ) {
        var complaint = complaintRepo.findById(id).orElseThrow();
        complaint.setStatus(status);
        complaintRepo.save(complaint);
        return "redirect:/admin/complaints";
    }
}