package com.hostelmanagement.controller;

import com.hostelmanagement.entity.Room;
import com.hostelmanagement.repository.RoomRepository;
import com.hostelmanagement.service.RoomService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/rooms")
public class AdminRoomController {

    private final RoomRepository roomRepo;
    private final RoomService roomService;

    public AdminRoomController(RoomRepository roomRepo, RoomService roomService) {
        this.roomRepo = roomRepo;
        this.roomService = roomService;
    }

    /* =========================
       LIST ROOMS
       ========================= */
    @GetMapping
    public String listRooms(Model model) {
        model.addAttribute("rooms", roomService.getAllRooms());
        return "admin/rooms";
    }

    /* =========================
       ADD ROOM FORM  ✅ FIXED
       ========================= */
    @GetMapping("/new")
    public String addRoomForm(Model model) {
        model.addAttribute("room", new Room());
        return "admin/room-form";
    }

    /* =========================
       SAVE ROOM
       ========================= */
    @PostMapping("/save")
    public String saveRoom(@ModelAttribute Room room) {
        roomRepo.save(room);
        return "redirect:/admin/rooms";
    }

    /* =========================
       DELETE ROOM
       ========================= */
    @GetMapping("/{id}/delete")
    public String deleteRoom(@PathVariable Long id) {
        roomRepo.deleteById(id);
        return "redirect:/admin/rooms";
    }
}