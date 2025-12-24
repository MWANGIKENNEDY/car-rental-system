package com.carrental.car_rental_ms.service;

import com.carrental.car_rental_ms.dto.BookingDTO;
import com.carrental.car_rental_ms.entity.Booking;
import com.carrental.car_rental_ms.entity.Customer;
import com.carrental.car_rental_ms.entity.Vehicle;
import com.carrental.car_rental_ms.mapper.BookingMapper;
import com.carrental.car_rental_ms.repository.BookingRepository;
import com.carrental.car_rental_ms.repository.CustomerRepository;
import com.carrental.car_rental_ms.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BookingService {
    private final BookingRepository bookingRepository;
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;
    private final BookingMapper bookingMapper;

    public List<BookingDTO> getAllBookings() {
        return bookingMapper.toDTOList(bookingRepository.findAll());
    }

    public BookingDTO getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
        return bookingMapper.toDTO(booking);
    }

    public BookingDTO createBooking(BookingDTO bookingDTO) {
        // Validate dates
        if (bookingDTO.getStartDate().isAfter(bookingDTO.getEndDate())) {
            throw new RuntimeException("Start date must be before end date");
        }
        
        if (bookingDTO.getStartDate().isBefore(LocalDate.now())) {
            throw new RuntimeException("Start date cannot be in the past");
        }

        // Get customer and vehicle
        Customer customer = customerRepository.findById(bookingDTO.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + bookingDTO.getCustomerId()));
        
        Vehicle vehicle = vehicleRepository.findById(bookingDTO.getVehicleId())
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + bookingDTO.getVehicleId()));

        // Check vehicle availability
        if (!isVehicleAvailable(vehicle.getId(), bookingDTO.getStartDate(), bookingDTO.getEndDate())) {
            throw new RuntimeException("Vehicle is not available for the selected dates");
        }

        // Calculate total price
        long days = ChronoUnit.DAYS.between(bookingDTO.getStartDate(), bookingDTO.getEndDate()) + 1;
        BigDecimal totalPrice = vehicle.getPricePerDay().multiply(BigDecimal.valueOf(days));

        // Create booking
        Booking booking = bookingMapper.toEntity(bookingDTO);
        booking.setCustomer(customer);
        booking.setVehicle(vehicle);
        booking.setTotalPrice(totalPrice);
        booking.setStatus(Booking.BookingStatus.CONFIRMED);

        // Update vehicle availability
        vehicle.setAvailabilityStatus(Vehicle.AvailabilityStatus.RENTED);
        vehicleRepository.save(vehicle);

        return bookingMapper.toDTO(bookingRepository.save(booking));
    }

    public BookingDTO updateBooking(Long id, BookingDTO bookingDTO) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));

        // If dates are being updated, check availability
        if (bookingDTO.getStartDate() != null && bookingDTO.getEndDate() != null) {
            if (bookingDTO.getStartDate().isAfter(bookingDTO.getEndDate())) {
                throw new RuntimeException("Start date must be before end date");
            }
            
            if (!isVehicleAvailable(booking.getVehicle().getId(), bookingDTO.getStartDate(), bookingDTO.getEndDate(), id)) {
                throw new RuntimeException("Vehicle is not available for the selected dates");
            }

            // Recalculate total price
            long days = ChronoUnit.DAYS.between(bookingDTO.getStartDate(), bookingDTO.getEndDate()) + 1;
            BigDecimal totalPrice = booking.getVehicle().getPricePerDay().multiply(BigDecimal.valueOf(days));
            booking.setTotalPrice(totalPrice);
            booking.setStartDate(bookingDTO.getStartDate());
            booking.setEndDate(bookingDTO.getEndDate());
        }

        return bookingMapper.toDTO(bookingRepository.save(booking));
    }

    public void deleteBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
        
        // Update vehicle availability if booking is active
        if (booking.getStatus() == Booking.BookingStatus.CONFIRMED || 
            booking.getStatus() == Booking.BookingStatus.PAID) {
            Vehicle vehicle = booking.getVehicle();
            vehicle.setAvailabilityStatus(Vehicle.AvailabilityStatus.AVAILABLE);
            vehicleRepository.save(vehicle);
        }
        
        bookingRepository.deleteById(id);
    }

    public boolean isVehicleAvailable(Long vehicleId, LocalDate startDate, LocalDate endDate) {
        return isVehicleAvailable(vehicleId, startDate, endDate, null);
    }

    public boolean isVehicleAvailable(Long vehicleId, LocalDate startDate, LocalDate endDate, Long excludeBookingId) {
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + vehicleId));

        // Check if vehicle is in maintenance
        if (vehicle.getAvailabilityStatus() == Vehicle.AvailabilityStatus.MAINTENANCE) {
            return false;
        }

        // Check for overlapping bookings
        List<Booking> overlappingBookings = bookingRepository.findOverlappingBookings(vehicleId, startDate, endDate);
        
        if (excludeBookingId != null) {
            overlappingBookings.removeIf(b -> b.getId().equals(excludeBookingId));
        }

        return overlappingBookings.isEmpty();
    }

    public void markBookingAsPaid(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + bookingId));
        booking.setStatus(Booking.BookingStatus.PAID);
        bookingRepository.save(booking);
    }
}

