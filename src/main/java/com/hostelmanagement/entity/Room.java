package com.hostelmanagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "room")
public class Room {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "room_number", nullable = false, unique = true)
    private String roomNumber;

    @Column(nullable = false)
    private int capacity;

    // 🔑 matches DB column
    @Column(name = "occupied_count", nullable = false)
    private int occupiedCount = 0;

    // 🔑 THIS was missing
    @Column(name = "occupied_beds", nullable = false)
    private int occupiedBeds = 0;

    /* =========================
       BUSINESS LOGIC
       ========================= */
    public boolean isFull() {
        return occupiedBeds >= capacity;
    }

    /* =========================
       GETTERS & SETTERS
       ========================= */
    public Long getId() {
        return id;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getOccupiedCount() {
        return occupiedCount;
    }

    public void setOccupiedCount(int occupiedCount) {
        this.occupiedCount = occupiedCount;
    }

    public int getOccupiedBeds() {
        return occupiedBeds;
    }

    public void setOccupiedBeds(int occupiedBeds) {
        this.occupiedBeds = occupiedBeds;
    }
}