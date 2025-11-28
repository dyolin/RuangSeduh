package com.example.ruangseduh.repository.order;

import com.example.ruangseduh.mapper.OrderMapper;
import com.example.ruangseduh.model.transaction.Order;
import com.example.ruangseduh.model.transaction.OrderItem;
import com.example.ruangseduh.repository.Command;
import com.example.ruangseduh.util.DatabaseManager;
import org.apache.ibatis.session.SqlSession;

public class InsertOrderItem implements Command {

    private OrderItem orderItem;

    public InsertOrderItem(OrderItem orderItem) {
        this.orderItem = orderItem;
    }

    @Override
    public void execute() {
        SqlSession session = DatabaseManager.getInstance().getConnection();

        try {
            OrderMapper orderMapper = session.getMapper(OrderMapper.class);
            orderMapper.insertOrderItem(orderItem);
            session.commit();
        }finally{
            session.close();
        }
    }
}
