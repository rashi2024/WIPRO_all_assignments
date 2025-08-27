package com.payment.repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.payment.model.Payment;

public interface PaymentRepository extends JpaRepository<Payment,Long> {

}
