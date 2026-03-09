package com.hostelmanagement.repository;

import com.hostelmanagement.entity.FeePlan;
import com.hostelmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FeePlanRepository extends JpaRepository<FeePlan, Long> {

    boolean existsByStudentAndMonth(Student student, String month);

    List<FeePlan> findByStudent(Student student);

    void deleteByStudent(Student student);
}