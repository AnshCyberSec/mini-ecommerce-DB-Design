package com.gravity.ecommerce.dto;

import lombok.*;

import java.time.LocalDate;
import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {
    private Long id;
    private Long customerId;
    private LocalDate orderDate;
    private List<OrderItemDTO> orderItems;
}
