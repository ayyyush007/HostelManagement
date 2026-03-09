package com.hostelmanagement.service;

import com.hostelmanagement.entity.Room;
import com.hostelmanagement.entity.Student;
import com.hostelmanagement.repository.RoomRepository;
import com.hostelmanagement.repository.StudentFeeRepository;
import com.hostelmanagement.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepo;
    private final RoomRepository roomRepo;
    private final StudentFeeRepository studentFeeRepo;

    public StudentService(
            StudentRepository studentRepo,
            RoomRepository roomRepo,
            StudentFeeRepository studentFeeRepo
    ) {
        this.studentRepo = studentRepo;
        this.roomRepo = roomRepo;
        this.studentFeeRepo = studentFeeRepo;
    }

    /* =========================
       ASSIGN ROOM (SAFE)
       ========================= */
    public void assignRoom(Long studentId, Long roomId) {

        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Room newRoom = roomRepo.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        Room currentRoom = student.getRoom();

        if (currentRoom != null && currentRoom.getId().equals(newRoom.getId())) {
            return;
        }

        if (currentRoom != null) {
            long count = studentRepo.countByRoomId(currentRoom.getId());
            currentRoom.setOccupiedCount((int) Math.max(0, count - 1));
            roomRepo.save(currentRoom);
        }

        long actualOccupancy = studentRepo.countByRoomId(newRoom.getId());

        if (actualOccupancy >= newRoom.getCapacity()) {
            throw new RuntimeException("Room is full");
        }

        student.setRoom(newRoom);
        studentRepo.save(student);

        newRoom.setOccupiedCount((int) actualOccupancy + 1);
        roomRepo.save(newRoom);
    }

    /* =========================
       UNASSIGN ROOM
       ========================= */
    public void unassignRoom(Long studentId) {

        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        if (student.getRoom() == null) return;

        Room room = student.getRoom();

        student.setRoom(null);
        studentRepo.save(student);

        long actualOccupancy = studentRepo.countByRoomId(room.getId());
        room.setOccupiedCount((int) actualOccupancy);
        roomRepo.save(room);
    }

    /* =========================
       DELETE STUDENT (🔥 FIXED 🔥)
       ========================= */
    public void deleteStudent(Long studentId) {

        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // 🚫 HARD BLOCK IF FEES EXIST
        if (studentFeeRepo.existsByStudent(student)) {
            throw new IllegalStateException("Student has fee records");
        }

        Room room = student.getRoom();

        studentRepo.delete(student);

        if (room != null) {
            long actualOccupancy = studentRepo.countByRoomId(room.getId());
            room.setOccupiedCount((int) actualOccupancy);
            roomRepo.save(room);
        }
    }
}