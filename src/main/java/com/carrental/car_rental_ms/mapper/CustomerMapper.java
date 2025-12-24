package com.carrental.car_rental_ms.mapper;

import com.carrental.car_rental_ms.dto.CustomerDTO;
import com.carrental.car_rental_ms.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CustomerMapper {
    CustomerDTO toDTO(Customer customer);
    Customer toEntity(CustomerDTO customerDTO);
    List<CustomerDTO> toDTOList(List<Customer> customers);
    void updateEntityFromDTO(CustomerDTO customerDTO, @MappingTarget Customer customer);
}

