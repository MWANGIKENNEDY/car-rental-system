package com.carrental.car_rental_ms.service;

import com.carrental.car_rental_ms.dto.VehicleDTO;
import com.carrental.car_rental_ms.entity.Vehicle;
import com.carrental.car_rental_ms.mapper.VehicleMapper;
import com.carrental.car_rental_ms.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class VehicleService {
    private final VehicleRepository vehicleRepository;
    private final VehicleMapper vehicleMapper;

    public List<VehicleDTO> getAllVehicles() {
        return vehicleMapper.toDTOList(vehicleRepository.findAll());
    }

    public VehicleDTO getVehicleById(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + id));
        return vehicleMapper.toDTO(vehicle);
    }

    public VehicleDTO createVehicle(VehicleDTO vehicleDTO) {
        Vehicle vehicle = vehicleMapper.toEntity(vehicleDTO);
        if (vehicle.getAvailabilityStatus() == null) {
            vehicle.setAvailabilityStatus(Vehicle.AvailabilityStatus.AVAILABLE);
        }
        return vehicleMapper.toDTO(vehicleRepository.save(vehicle));
    }

    public VehicleDTO updateVehicle(Long id, VehicleDTO vehicleDTO) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + id));
        vehicleMapper.updateEntityFromDTO(vehicleDTO, vehicle);
        return vehicleMapper.toDTO(vehicleRepository.save(vehicle));
    }

    public void deleteVehicle(Long id) {
        if (!vehicleRepository.existsById(id)) {
            throw new RuntimeException("Vehicle not found with id: " + id);
        }
        vehicleRepository.deleteById(id);
    }

    public List<VehicleDTO> getAvailableVehicles() {
        return vehicleMapper.toDTOList(
                vehicleRepository.findByAvailabilityStatus(Vehicle.AvailabilityStatus.AVAILABLE)
        );
    }
}

