package com.hostelmanagement.service;

import com.hostelmanagement.entity.Room;
import com.hostelmanagement.repository.RoomRepository;
import com.hostelmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    private final RoomRepository roomRepo;
    private final StudentRepository studentRepo;

    public RoomService(RoomRepository roomRepo,
                       StudentRepository studentRepo) {
        this.roomRepo = roomRepo;
        this.studentRepo = studentRepo;
    }

    public List<Room> getAllRooms() {
        return roomRepo.findAll();
    }

    public List<Room> getAvailableRooms() {
        return roomRepo.findAvailableRooms();
    }

    /** ✅ FIXED: uses Room entity (matches repository) */
    public long getOccupiedBeds(Long roomId) {
        Room room = roomRepo.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        return studentRepo.countByRoom(room);
    }
}