package com.example.ruangseduh.model.product;

import lombok.*;

@Data
public class Specialty extends Product{

    public Specialty(){}

    public Specialty(int id, String productName, int productQuantity, double productPrice, String productType, String productDescription, byte[] productImage) {
        super(id, productName, productQuantity, productPrice, productType, productDescription, productImage);
    }

    public Specialty(String productName, int productQuantity, double productPrice, String productType, String productDescription, byte[] productImage) {
        super(productName, productQuantity, productPrice, productType, productDescription, productImage);
    }

    @Override
    public void createProduct(){
        this.setProductType("Espresso");
        System.out.println(super.getProductType()+ "created");
    }
}
