package com.gravity.ecommerce.mapper;

import com.gravity.ecommerce.dto.OrderDTO;
import com.gravity.ecommerce.model.Customer;
import com.gravity.ecommerce.model.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(source = "customer.id", target = "customerId")
    OrderDTO toDTO(Order order);

    @Mapping(source = "customerId", target = "customer", qualifiedByName = "mapCustomerById")
    Order toEntity(OrderDTO dto);

    @Named("mapCustomerById")
    default Customer mapCustomerById(Long id) {
        if (id == null) return null;
        Customer customer = new Customer();
        customer.setId(id);
        return customer;
    }
}
