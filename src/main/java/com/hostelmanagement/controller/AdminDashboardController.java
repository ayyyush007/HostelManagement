package com.hostelmanagement.controller;

import com.hostelmanagement.repository.RoomRepository;
import com.hostelmanagement.repository.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminDashboardController {

    private final RoomRepository roomRepository;
    private final StudentRepository studentRepository;

    public AdminDashboardController(
            RoomRepository roomRepository,
            StudentRepository studentRepository
    ) {
        this.roomRepository = roomRepository;
        this.studentRepository = studentRepository;
    }

    @GetMapping("/admin/dashboard")
    public String dashboard(Model model) {

        long totalRooms = roomRepository.count();
        long occupiedRooms = roomRepository.countOccupiedRooms();
        long fullyFilledRooms = roomRepository.countFullyFilledRooms();
        long totalStudents = studentRepository.count();

        model.addAttribute("totalRooms", totalRooms);
        model.addAttribute("occupiedRooms", occupiedRooms);
        model.addAttribute("fullyFilledRooms", fullyFilledRooms);
        model.addAttribute("totalStudents", totalStudents);

        return "admin/dashboard";
    }
}