package com.example.ruangseduh.repository.cart;

import com.example.ruangseduh.mapper.CartMapper;
import com.example.ruangseduh.repository.Command;
import com.example.ruangseduh.util.DatabaseManager;
import org.apache.ibatis.session.SqlSession;

public class DeleteCartItemCommand implements Command {
    private int cartId;

    public DeleteCartItemCommand(int cartId) {
        this.cartId = cartId;
    }

    @Override
    public void execute() {
        SqlSession session = DatabaseManager.getInstance().getConnection();

        try{
            CartMapper cartMapper = session.getMapper(CartMapper.class);
            cartMapper.deleteItemById(cartId);
            session.commit();
        }finally{
            session.close();
        }
    }
}
