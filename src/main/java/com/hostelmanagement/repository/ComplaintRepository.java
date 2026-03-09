package com.hostelmanagement.repository;

import com.hostelmanagement.entity.Complaint;
import com.hostelmanagement.entity.ComplaintStatus;
import com.hostelmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

    // ✅ REQUIRED for StudentComplaintController
    List<Complaint> findByStudent(Student student);

    // ✅ REQUIRED for AdminDashboardController
    long countByStatus(ComplaintStatus status);
}