package com.example.ruangseduh.service;

import com.example.ruangseduh.mapper.ProductMapper;
import com.example.ruangseduh.model.product.Product;
import com.example.ruangseduh.repository.*;
import com.example.ruangseduh.repository.product.AddProductCommand;
import com.example.ruangseduh.repository.product.DeleteProductCommand;
import com.example.ruangseduh.repository.product.UpdateProductCommand;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductMapper productMapper;

    @Transactional
    public void addProduct(Product product) {

        Command addProductCommand = new AddProductCommand(product);
        addProductCommand.execute();
    }

    public List<Product> getAllProducts() {
        return productMapper.getAllProducts();
    }

    @Transactional
    public void deleteProductById(int id) {
        Command deleteProductCommand = new DeleteProductCommand(id);
        deleteProductCommand.execute();
    }

    public Product getProductById(int id) {
        return productMapper.getProductById(id);
    }

    @Transactional
    public void updateProduct(Product product) {
        Command updateCommand = new UpdateProductCommand(product);
        updateCommand.execute();
    }

}
