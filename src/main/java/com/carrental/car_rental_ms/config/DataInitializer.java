package com.carrental.car_rental_ms.config;

import com.carrental.car_rental_ms.entity.Customer;
import com.carrental.car_rental_ms.entity.Vehicle;
import com.carrental.car_rental_ms.repository.CustomerRepository;
import com.carrental.car_rental_ms.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

// @Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final VehicleRepository vehicleRepository;
    private final CustomerRepository customerRepository;

    @Override
    public void run(String... args) {
        try {
            if (vehicleRepository.count() == 0) {
                initializeVehicles();
            }
            if (customerRepository.count() == 0) {
                initializeCustomers();
            }
        } catch (Exception e) {
            System.out.println("Data initialization skipped - tables may not be ready yet");
        }
    }

    private void initializeVehicles() {
        vehicleRepository.save(Vehicle.builder()
                .brand("Toyota")
                .model("Camry")
                .year(2023)
                .pricePerDay(new BigDecimal("50.00"))
                .availabilityStatus(Vehicle.AvailabilityStatus.AVAILABLE)
                .build());

        vehicleRepository.save(Vehicle.builder()
                .brand("Honda")
                .model("Civic")
                .year(2023)
                .pricePerDay(new BigDecimal("45.00"))
                .availabilityStatus(Vehicle.AvailabilityStatus.AVAILABLE)
                .build());

        vehicleRepository.save(Vehicle.builder()
                .brand("BMW")
                .model("3 Series")
                .year(2024)
                .pricePerDay(new BigDecimal("120.00"))
                .availabilityStatus(Vehicle.AvailabilityStatus.AVAILABLE)
                .build());

        vehicleRepository.save(Vehicle.builder()
                .brand("Mercedes-Benz")
                .model("C-Class")
                .year(2024)
                .pricePerDay(new BigDecimal("130.00"))
                .availabilityStatus(Vehicle.AvailabilityStatus.AVAILABLE)
                .build());

        vehicleRepository.save(Vehicle.builder()
                .brand("Ford")
                .model("Mustang")
                .year(2023)
                .pricePerDay(new BigDecimal("100.00"))
                .availabilityStatus(Vehicle.AvailabilityStatus.AVAILABLE)
                .build());

        vehicleRepository.save(Vehicle.builder()
                .brand("Tesla")
                .model("Model 3")
                .year(2024)
                .pricePerDay(new BigDecimal("150.00"))
                .availabilityStatus(Vehicle.AvailabilityStatus.AVAILABLE)
                .build());

        vehicleRepository.save(Vehicle.builder()
                .brand("Nissan")
                .model("Altima")
                .year(2023)
                .pricePerDay(new BigDecimal("48.00"))
                .availabilityStatus(Vehicle.AvailabilityStatus.MAINTENANCE)
                .build());

        vehicleRepository.save(Vehicle.builder()
                .brand("Audi")
                .model("A4")
                .year(2024)
                .pricePerDay(new BigDecimal("125.00"))
                .availabilityStatus(Vehicle.AvailabilityStatus.AVAILABLE)
                .build());
    }

    private void initializeCustomers() {
        customerRepository.save(Customer.builder()
                .name("John Doe")
                .email("john.doe@example.com")
                .phone("+1-555-0101")
                .build());

        customerRepository.save(Customer.builder()
                .name("Jane Smith")
                .email("jane.smith@example.com")
                .phone("+1-555-0102")
                .build());

        customerRepository.save(Customer.builder()
                .name("Bob Johnson")
                .email("bob.johnson@example.com")
                .phone("+1-555-0103")
                .build());

        customerRepository.save(Customer.builder()
                .name("Alice Williams")
                .email("alice.williams@example.com")
                .phone("+1-555-0104")
                .build());

        customerRepository.save(Customer.builder()
                .name("Charlie Brown")
                .email("charlie.brown@example.com")
                .phone("+1-555-0105")
                .build());
    }
}

