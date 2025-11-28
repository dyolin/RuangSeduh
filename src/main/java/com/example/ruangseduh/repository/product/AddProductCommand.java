package com.example.ruangseduh.repository.product;

import com.example.ruangseduh.mapper.ProductMapper;
import com.example.ruangseduh.model.product.Product;
import com.example.ruangseduh.repository.Command;
import com.example.ruangseduh.util.DatabaseManager;
import org.apache.ibatis.session.SqlSession;

public class AddProductCommand implements Command {
    private Product product;

    public AddProductCommand(Product product) {
        this.product = product;
    }

    @Override
    public void execute() {
        SqlSession session = DatabaseManager.getInstance().getConnection();

        try{
            ProductMapper mapper = session.getMapper(ProductMapper.class);
            mapper.addNewProduct(product); //add new product to database
            session.commit();
        }finally {
            session.close();
        }
    }
}
