package com.example.ruangseduh.model.product;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
public abstract class Product {
    private int id;
    @NonNull private String productName;
    @NonNull private int productQuantity;
    @NonNull private double productPrice;
    @NonNull private String productType;
    @NonNull private String productDescription;
    @NonNull private byte[] productImage;

    public abstract void createProduct();
}