package com.hostelmanagement.repository;

import com.hostelmanagement.entity.Student;
import com.hostelmanagement.entity.StudentFee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentFeeRepository extends JpaRepository<StudentFee, Long> {

    /* =========================
       GET FEES OF A STUDENT
       ========================= */
    List<StudentFee> findByStudent(Student student);

    /* =========================
       DELETE FEES (FK FIX)
       ========================= */
    void deleteByStudent(Student student);

    /* =========================
       CHECK IF ANY FEE EXISTS
       ========================= */
    boolean existsByStudent(Student student);

    /* =========================
       DASHBOARD – TOTAL PENDING FEES
       ========================= */
    @Query("""
        SELECT COUNT(sf)
        FROM StudentFee sf
        WHERE sf.paidAmount < sf.totalAmount
    """)
    long countPendingFees();

    /* =========================
       STUDENT LIST – PAID / UNPAID BADGE
       ========================= */
    @Query("""
        SELECT COUNT(sf) > 0
        FROM StudentFee sf
        WHERE sf.student = :student
          AND sf.paidAmount < sf.totalAmount
    """)
    boolean hasPendingFee(@Param("student") Student student);
}