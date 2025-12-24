package com.carrental.car_rental_ms.controller;

import com.carrental.car_rental_ms.dto.BookingDTO;
import com.carrental.car_rental_ms.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
@Tag(name = "Booking Management", description = "APIs for managing vehicle bookings and availability")
public class BookingController {
    private final BookingService bookingService;

    @GetMapping
    @Operation(summary = "Get all bookings", description = "Retrieve a list of all bookings in the system")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved all bookings")
    public ResponseEntity<List<BookingDTO>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get booking by ID", description = "Retrieve a specific booking by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Booking found successfully"),
        @ApiResponse(responseCode = "404", description = "Booking not found")
    })
    public ResponseEntity<BookingDTO> getBookingById(
            @Parameter(description = "ID of the booking to retrieve") @PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }

    @PostMapping
    @Operation(summary = "Create a new booking", description = "Create a new vehicle booking with automatic price calculation")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Booking created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid booking data or vehicle not available")
    })
    public ResponseEntity<BookingDTO> createBooking(@Valid @RequestBody BookingDTO bookingDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookingService.createBooking(bookingDTO));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a booking", description = "Update an existing booking's information")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Booking updated successfully"),
        @ApiResponse(responseCode = "404", description = "Booking not found"),
        @ApiResponse(responseCode = "400", description = "Invalid booking data")
    })
    public ResponseEntity<BookingDTO> updateBooking(
            @Parameter(description = "ID of the booking to update") @PathVariable Long id,
            @Valid @RequestBody BookingDTO bookingDTO) {
        return ResponseEntity.ok(bookingService.updateBooking(id, bookingDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a booking", description = "Cancel and remove a booking from the system")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Booking deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Booking not found")
    })
    public ResponseEntity<Void> deleteBooking(
            @Parameter(description = "ID of the booking to delete") @PathVariable Long id) {
        bookingService.deleteBooking(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/availability")
    @Operation(summary = "Check vehicle availability", description = "Check if a vehicle is available for booking during specified dates")
    @ApiResponse(responseCode = "200", description = "Availability check completed successfully")
    public ResponseEntity<Boolean> checkAvailability(
            @Parameter(description = "ID of the vehicle to check") @RequestParam Long vehicleId,
            @Parameter(description = "Start date for the booking (YYYY-MM-DD)") @RequestParam LocalDate startDate,
            @Parameter(description = "End date for the booking (YYYY-MM-DD)") @RequestParam LocalDate endDate) {
        boolean available = bookingService.isVehicleAvailable(vehicleId, startDate, endDate);
        return ResponseEntity.ok(available);
    }
}

