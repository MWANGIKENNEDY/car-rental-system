package com.carrental.car_rental_ms.repository;

import com.carrental.car_rental_ms.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByBookingId(Long bookingId);
    Optional<Payment> findByBookingIdAndStatus(Long bookingId, Payment.PaymentStatus status);
}

