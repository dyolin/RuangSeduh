package com.example.ruangseduh.mapper;

import com.example.ruangseduh.model.product.Product;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProductMapper {
    int addNewProduct(Product product);
    List<Product> getAllProducts();
    void deleteProductById(int id);
    Product getProductById(int id);
    void updateProduct(Product product);
}
