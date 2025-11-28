package com.example.ruangseduh.model.transaction;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OrderItemDTO {
    private int orderId;
    private int productId;
    private String productName;
    private double price;
}
