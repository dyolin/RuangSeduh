package com.example.ruangseduh.model.transaction;

import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OrderDTO {
    private int orderId;
    private String status;
    private List<OrderItemDTO> items;
}
