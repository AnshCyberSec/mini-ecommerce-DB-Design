package com.gravity.ecommerce.mapper;

import com.gravity.ecommerce.dto.OrderItemDTO;
import com.gravity.ecommerce.model.Order;
import com.gravity.ecommerce.model.OrderItem;
import com.gravity.ecommerce.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface OrderItemMapper {

    // Entity -> DTO
    @Mapping(source = "product.id", target = "productId")
    @Mapping(source = "order.id", target = "orderId")
    OrderItemDTO toDTO(OrderItem orderItem);

    // DTO -> Entity
    @Mapping(source = "productId", target = "product", qualifiedByName = "mapProductById")
    @Mapping(source = "orderId", target = "order", qualifiedByName = "mapOrderById")
    OrderItem toEntity(OrderItemDTO dto);

    @Named("mapProductById")
    default Product mapProductById(Long id) {
        if (id == null) return null;
        Product product = new Product();
        product.setId(id);
        return product;
    }

    @Named("mapOrderById")
    default Order mapOrderById(Long id) {
        if (id == null) return null;
        Order order = new Order();
        order.setId(id);
        return order;
    }
}
