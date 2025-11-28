package com.example.ruangseduh.repository.order;

import com.example.ruangseduh.mapper.OrderMapper;
import com.example.ruangseduh.repository.Command;
import com.example.ruangseduh.util.DatabaseManager;
import org.apache.ibatis.session.SqlSession;

public class UpdateOrderStatusCommand implements Command {
    private int orderId;
    private String status;

    public UpdateOrderStatusCommand(int orderId, String status) {
        this.orderId = orderId;
        this.status = status;
    }

    @Override
    public void execute() {
        SqlSession session = DatabaseManager.getInstance().getConnection();

        try{
            OrderMapper orderMapper = session.getMapper(OrderMapper.class);
            orderMapper.updateOrderStatus(orderId, status);
            session.commit();
        }finally{
            session.close();
        }
    }
}
