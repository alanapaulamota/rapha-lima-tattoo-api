package com.example.tattoo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tattoo.model.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

}
