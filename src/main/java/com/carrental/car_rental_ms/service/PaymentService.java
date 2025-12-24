package com.carrental.car_rental_ms.service;

import com.carrental.car_rental_ms.dto.PaymentDTO;
import com.carrental.car_rental_ms.entity.Booking;
import com.carrental.car_rental_ms.entity.Payment;
import com.carrental.car_rental_ms.mapper.PaymentMapper;
import com.carrental.car_rental_ms.repository.BookingRepository;
import com.carrental.car_rental_ms.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;
    private final PaymentMapper paymentMapper;
    private final BookingService bookingService;

    public List<PaymentDTO> getAllPayments() {
        return paymentMapper.toDTOList(paymentRepository.findAll());
    }

    public PaymentDTO getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));
        return paymentMapper.toDTO(payment);
    }

    public List<PaymentDTO> getPaymentsByBookingId(Long bookingId) {
        return paymentMapper.toDTOList(paymentRepository.findByBookingId(bookingId));
    }

    public PaymentDTO createPayment(PaymentDTO paymentDTO) {
        Booking booking = bookingRepository.findById(paymentDTO.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + paymentDTO.getBookingId()));

        // Validate payment amount matches booking total
        if (paymentDTO.getAmount().compareTo(booking.getTotalPrice()) != 0) {
            throw new RuntimeException("Payment amount must match booking total price: " + booking.getTotalPrice());
        }

        // Check if payment already exists and is completed
        paymentRepository.findByBookingIdAndStatus(paymentDTO.getBookingId(), Payment.PaymentStatus.COMPLETED)
                .ifPresent(p -> {
                    throw new RuntimeException("Payment already completed for this booking");
                });

        Payment payment = paymentMapper.toEntity(paymentDTO);
        payment.setBooking(booking);
        payment.setStatus(Payment.PaymentStatus.PENDING);
        payment.setPaymentDate(LocalDateTime.now());

        // Mock payment processing - always succeeds
        payment.setStatus(Payment.PaymentStatus.COMPLETED);

        // Mark booking as PAID
        bookingService.markBookingAsPaid(booking.getId());

        return paymentMapper.toDTO(paymentRepository.save(payment));
    }

    public PaymentDTO updatePayment(Long id, PaymentDTO paymentDTO) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));
        
        paymentMapper.updateEntityFromDTO(paymentDTO, payment);
        return paymentMapper.toDTO(paymentRepository.save(payment));
    }

    public void deletePayment(Long id) {
        if (!paymentRepository.existsById(id)) {
            throw new RuntimeException("Payment not found with id: " + id);
        }
        paymentRepository.deleteById(id);
    }
}

