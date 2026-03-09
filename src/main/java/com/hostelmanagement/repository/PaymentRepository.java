package com.hostelmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hostelmanagement.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}