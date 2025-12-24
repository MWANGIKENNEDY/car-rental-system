package com.carrental.car_rental_ms.mapper;

import com.carrental.car_rental_ms.dto.BookingDTO;
import com.carrental.car_rental_ms.entity.Booking;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface BookingMapper {
    @Mapping(target = "customerId", source = "customer.id")
    @Mapping(target = "vehicleId", source = "vehicle.id")
    @Mapping(target = "customerName", source = "customer.name")
    @Mapping(target = "vehicleModel", expression = "java(mapVehicleModel(booking))")
    BookingDTO toDTO(Booking booking);
    
    default String mapVehicleModel(Booking booking) {
        if (booking == null || booking.getVehicle() == null) {
            return null;
        }
        return booking.getVehicle().getBrand() + " " + booking.getVehicle().getModel();
    }
    
    @Mapping(target = "customer", ignore = true)
    @Mapping(target = "vehicle", ignore = true)
    @Mapping(target = "status", ignore = true)
    Booking toEntity(BookingDTO bookingDTO);
    
    List<BookingDTO> toDTOList(List<Booking> bookings);
    
    @Mapping(target = "customer", ignore = true)
    @Mapping(target = "vehicle", ignore = true)
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDTO(BookingDTO bookingDTO, @MappingTarget Booking booking);
}

