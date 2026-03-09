package com.hostelmanagement.repository;

import com.hostelmanagement.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    /* =========================
       AVAILABLE ROOMS
       ========================= */
    @Query("""
        SELECT r
        FROM Room r
        WHERE (
            SELECT COUNT(s)
            FROM Student s
            WHERE s.room = r
        ) < r.capacity
    """)
    List<Room> findAvailableRooms();

    /* =========================
       OCCUPIED ROOMS
       ========================= */
    @Query("""
        SELECT COUNT(DISTINCT r.id)
        FROM Room r
        JOIN Student s ON s.room = r
    """)
    long countOccupiedRooms();

    /* =========================
       FULLY FILLED ROOMS
       ========================= */
    @Query("""
        SELECT COUNT(r.id)
        FROM Room r
        WHERE (
            SELECT COUNT(s)
            FROM Student s
            WHERE s.room = r
        ) >= r.capacity
    """)
    long countFullyFilledRooms();
}