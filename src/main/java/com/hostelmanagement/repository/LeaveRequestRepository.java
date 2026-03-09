package com.hostelmanagement.repository;

import com.hostelmanagement.entity.LeaveRequest;
import com.hostelmanagement.entity.LeaveStatus;
import com.hostelmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {

    List<LeaveRequest> findByStudent(Student student);

    List<LeaveRequest> findByStatus(LeaveStatus status);
}