package com.carrental.car_rental_ms.mapper;

import com.carrental.car_rental_ms.dto.VehicleDTO;
import com.carrental.car_rental_ms.entity.Vehicle;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", 
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface VehicleMapper {
    VehicleDTO toDTO(Vehicle vehicle);
    Vehicle toEntity(VehicleDTO vehicleDTO);
    List<VehicleDTO> toDTOList(List<Vehicle> vehicles);
    void updateEntityFromDTO(VehicleDTO vehicleDTO, @MappingTarget Vehicle vehicle);
}

