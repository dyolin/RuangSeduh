package com.example.ruangseduh.repository.cart;

import com.example.ruangseduh.mapper.CartMapper;
import com.example.ruangseduh.model.transaction.Cart;
import com.example.ruangseduh.repository.Command;
import com.example.ruangseduh.util.DatabaseManager;
import org.apache.ibatis.session.SqlSession;

public class AddToCartCommand implements Command {

    private Cart cart;

    public AddToCartCommand(Cart cart) {
        this.cart = cart;
    }

    @Override
    public void execute() {

        SqlSession session = DatabaseManager.getInstance().getConnection();

        try{
            CartMapper cartMapper = session.getMapper(CartMapper.class);
            cartMapper.addCartItem(cart);
            session.commit();
        }finally {
            session.close();
        }
    }
}
