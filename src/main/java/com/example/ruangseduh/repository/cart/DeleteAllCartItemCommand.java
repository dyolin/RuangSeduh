package com.example.ruangseduh.repository.cart;

import com.example.ruangseduh.mapper.CartMapper;
import com.example.ruangseduh.repository.Command;
import com.example.ruangseduh.util.DatabaseManager;
import org.apache.ibatis.session.SqlSession;

public class DeleteAllCartItemCommand implements Command {
    private int userId;

    public DeleteAllCartItemCommand(int userId) {
        this.userId = userId;
    }

    @Override
    public void execute() {
        SqlSession session = DatabaseManager.getInstance().getConnection();

        try{
            CartMapper cartMapper = session.getMapper(CartMapper.class);
            cartMapper.removeAllItemFromCart(userId);
            session.commit();
        }finally{
            session.close();
        }
    }
}
