package com.gravity.ecommerce.mapper;

import com.gravity.ecommerce.dto.CustomerDTO;
import com.gravity.ecommerce.model.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    // Convert entity to DTO
    CustomerDTO toDTO(Customer customer);

    // Convert DTO to entity
    Customer toEntity(CustomerDTO dto);


}
