package com.example.ruangseduh.mapper;

import com.example.ruangseduh.model.transaction.Order;
import com.example.ruangseduh.model.transaction.OrderItem;
import com.example.ruangseduh.model.transaction.OrderItemDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface OrderMapper {
    void insertOrder(Order order);
    void insertOrderItem(OrderItem orderItem);
    List<Order> getOrdersByUserId(int userId);
    List<Order> getAllOrders();
    List<OrderItemDTO> getOrderItemsWithProduct(int orderId);
    void updateOrderStatus(int orderId, String status);
    String getOrderStatusById(int orderId);
}
