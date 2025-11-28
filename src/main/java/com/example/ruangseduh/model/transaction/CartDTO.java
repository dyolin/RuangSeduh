package com.example.ruangseduh.model.transaction;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
public class CartDTO {
    private int id;
    @NonNull private int userId;
    @NonNull private int productId;
    @NonNull private String productName;
    @NonNull private double productPrice;
}
