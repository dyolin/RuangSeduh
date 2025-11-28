package com.example.ruangseduh.model.product;

import lombok.*;

@Data
public class Cappuccino extends Product{

    public Cappuccino(){}

    public Cappuccino(int id, String productName, int productQuantity, double productPrice, String productType, String productDescription, byte[] productImage) {
        super(id, productName, productQuantity, productPrice, productType, productDescription, productImage);
    }

    public Cappuccino(String productName, int productQuantity, double productPrice, String productType, String productDescription, byte[] productImage) {
        super(productName, productQuantity, productPrice, productType, productDescription, productImage);
    }

    @Override
    public void createProduct(){
        System.out.println(super.getProductType()+ "created");
    }
}
