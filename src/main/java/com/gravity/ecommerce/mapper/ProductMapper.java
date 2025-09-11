package com.gravity.ecommerce.mapper;

import com.gravity.ecommerce.dto.ProductDTO;
import com.gravity.ecommerce.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ProductMapper {


    ProductMapper INSTANCE = Mappers.getMapper(ProductMapper.class);

    // Convert entity to DTO
    ProductDTO toDTO(Product product);

    // Convert DTO to entity
    Product toEntity(ProductDTO dto);


}
