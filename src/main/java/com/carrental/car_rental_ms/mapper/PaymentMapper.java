package com.carrental.car_rental_ms.mapper;

import com.carrental.car_rental_ms.dto.PaymentDTO;
import com.carrental.car_rental_ms.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface PaymentMapper {
    @Mapping(target = "bookingId", source = "booking.id")
    PaymentDTO toDTO(Payment payment);
    
    @Mapping(target = "booking", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "paymentDate", ignore = true)
    Payment toEntity(PaymentDTO paymentDTO);
    
    List<PaymentDTO> toDTOList(List<Payment> payments);
    
    @Mapping(target = "booking", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "paymentDate", ignore = true)
    void updateEntityFromDTO(PaymentDTO paymentDTO, @MappingTarget Payment payment);
}

