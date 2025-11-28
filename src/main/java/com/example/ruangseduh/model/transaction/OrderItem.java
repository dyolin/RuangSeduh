package com.example.ruangseduh.model.transaction;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
public class OrderItem {
    private int id;
    @NonNull private int orderId;
    @NonNull private int productId;
    @NonNull private double price;
}
