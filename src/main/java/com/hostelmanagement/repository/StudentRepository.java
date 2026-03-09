package com.hostelmanagement.repository;

import com.hostelmanagement.entity.Student;
import com.hostelmanagement.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    /* =========================
       COUNT STUDENTS IN A ROOM
       ========================= */

    // ✅ Works when you already have a Room entity
    long countByRoom(Room room);

    // ✅ SAFE & RECOMMENDED: works directly with room_id
    long countByRoomId(Long roomId);

    /* =========================
       GET STUDENTS BY ROOM
       ========================= */
    List<Student> findByRoom(Room room);

    /* =========================
       SEARCH STUDENTS
       ========================= */
    List<Student>
    findByNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrPhoneContainingIgnoreCase(
            String name,
            String email,
            String phone
    );
}