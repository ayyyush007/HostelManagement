package com.hostelmanagement.controller;

import com.hostelmanagement.entity.Room;
import com.hostelmanagement.entity.Student;
import com.hostelmanagement.repository.RoomRepository;
import com.hostelmanagement.repository.StudentFeeRepository;
import com.hostelmanagement.repository.StudentRepository;
import com.hostelmanagement.service.StudentService;
import com.hostelmanagement.service.exception.RoomFullException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin/students")
public class AdminStudentController {

    private final StudentRepository studentRepo;
    private final RoomRepository roomRepo;
    private final StudentService studentService;
    private final StudentFeeRepository studentFeeRepo;

    public AdminStudentController(
            StudentRepository studentRepo,
            RoomRepository roomRepo,
            StudentService studentService,
            StudentFeeRepository studentFeeRepo
    ) {
        this.studentRepo = studentRepo;
        this.roomRepo = roomRepo;
        this.studentService = studentService;
        this.studentFeeRepo = studentFeeRepo;
    }

    /* =========================
       LIST STUDENTS
       ========================= */
    @GetMapping
    public String list(Model model) {

        List<Student> students = studentRepo.findAll();
        Map<Long, Boolean> feeStatusMap = new HashMap<>();

        for (Student s : students) {
            boolean hasPending = studentFeeRepo.hasPendingFee(s);
            feeStatusMap.put(s.getId(), hasPending);
        }

        model.addAttribute("students", students);
        model.addAttribute("feeStatusMap", feeStatusMap);
        return "admin/students";
    }

    /* =========================
       ADD STUDENT FORM
       ========================= */
    @GetMapping("/new")
    public String addStudentForm(Model model) {
        Student student = new Student();
        student.setCheckInDate(LocalDate.now());
        model.addAttribute("student", student);
        return "admin/add-student";
    }

    /* =========================
       SAVE STUDENT
       ========================= */
    @PostMapping("/save")
    public String saveStudent(@ModelAttribute Student student) {

        if (student.getRoom() != null &&
            (student.getRoom().getId() == null || student.getRoom().getId() == 0)) {
            student.setRoom(null);
        }

        studentRepo.save(student);
        return "redirect:/admin/students";
    }

    /* =========================
       EDIT STUDENT
       ========================= */
    @GetMapping("/edit/{id}")
    public String editStudentForm(@PathVariable Long id, Model model) {
        model.addAttribute("student",
                studentRepo.findById(id).orElseThrow());
        return "admin/edit-student";
    }

    /* =========================
       UPDATE STUDENT
       ========================= */
    @PostMapping("/update/{id}")
    public String updateStudent(
            @PathVariable Long id,
            @ModelAttribute Student student
    ) {
        student.setId(id);

        if (student.getRoom() != null &&
            (student.getRoom().getId() == null || student.getRoom().getId() == 0)) {
            student.setRoom(null);
        }

        studentRepo.save(student);
        return "redirect:/admin/students";
    }

    /* =========================
       ASSIGN ROOM FORM
       ========================= */
    @GetMapping("/{id}/assign-room")
    public String assignRoomForm(@PathVariable Long id, Model model) {
        model.addAttribute("student",
                studentRepo.findById(id).orElseThrow());
        model.addAttribute("rooms",
                roomRepo.findAvailableRooms());
        return "admin/assign-room";
    }

    /* =========================
       ASSIGN ROOM ACTION
       ========================= */
    @PostMapping("/{id}/assign-room")
    public String assignRoom(
            @PathVariable Long id,
            @RequestParam(required = false) Long roomId,
            RedirectAttributes ra
    ) {
        try {
            if (roomId == null) {
                studentService.unassignRoom(id);
                ra.addFlashAttribute("success", "Room unassigned");
                return "redirect:/admin/students";
            }

            studentService.assignRoom(id, roomId);
            ra.addFlashAttribute("success", "Room assigned successfully");

        } catch (RoomFullException e) {
            ra.addFlashAttribute("error", e.getMessage());
            return "redirect:/admin/students/" + id + "/assign-room";
        }

        return "redirect:/admin/students";
    }

    /* =========================
       DELETE STUDENT (SAFE)
       ========================= */
    @PostMapping("/delete/{id}")
    public String deleteStudent(
            @PathVariable Long id,
            RedirectAttributes ra
    ) {
        try {
            studentService.deleteStudent(id);
            ra.addFlashAttribute("success", "Student deleted successfully");
        } catch (IllegalStateException e) {
            ra.addFlashAttribute(
                    "error",
                    "❌ Cannot delete student. Fee records exist."
            );
        }
        return "redirect:/admin/students";
    }
}