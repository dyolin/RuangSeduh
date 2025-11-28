package com.example.ruangseduh.repository.order;

import com.example.ruangseduh.mapper.OrderMapper;
import com.example.ruangseduh.model.transaction.Order;
import com.example.ruangseduh.repository.Command;
import com.example.ruangseduh.util.DatabaseManager;
import org.apache.ibatis.session.SqlSession;

public class InsertOrderCommand implements Command {
    private Order order;

    public InsertOrderCommand(Order order) {
        this.order = order;
    }

    @Override
    public void execute() {
        SqlSession session = DatabaseManager.getInstance().getConnection();

        try{
            OrderMapper orderMapper = session.getMapper(OrderMapper.class);
            orderMapper.insertOrder(order);
            session.commit();
        }finally{
            session.close();
        }
    }
}
