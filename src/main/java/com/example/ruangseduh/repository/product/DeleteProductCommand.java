package com.example.ruangseduh.repository.product;

import com.example.ruangseduh.mapper.ProductMapper;
import com.example.ruangseduh.repository.Command;
import com.example.ruangseduh.util.DatabaseManager;
import org.apache.ibatis.session.SqlSession;

public class DeleteProductCommand implements Command {
    private int productId;

    public DeleteProductCommand(int productId) {
        this.productId = productId;
    }

    @Override
    public void execute() {
        SqlSession session = DatabaseManager.getInstance().getConnection();

        try{
            ProductMapper mapper = session.getMapper(ProductMapper.class);
            mapper.deleteProductById(productId);
            session.commit();
        }finally {
            session.close();
        }
    }
}
