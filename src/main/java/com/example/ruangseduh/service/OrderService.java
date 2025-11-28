package com.example.ruangseduh.service;

import com.example.ruangseduh.mapper.OrderMapper;
import com.example.ruangseduh.model.transaction.*;
import com.example.ruangseduh.observer.AdminObserver;
import com.example.ruangseduh.observer.UserObserver;
import com.example.ruangseduh.repository.Command;
import com.example.ruangseduh.repository.order.InsertOrderCommand;
import com.example.ruangseduh.repository.order.InsertOrderItem;
import com.example.ruangseduh.repository.order.UpdateOrderStatusCommand;
import com.example.ruangseduh.service.templatePattern.UserOrderProcess;
import com.example.ruangseduh.state.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    @Autowired
    private OrderMapper orderMapper;

    private final Map<Integer, OrderContext> orderContextMap = new HashMap<>();

    public int saveOrder(List<CartDTO> cartItems, int userId) {

        Order order = new Order();
        order.setUserId(userId);
        order.setStatus("Processing");

        Command insertOrderCommand = new InsertOrderCommand(order);
        insertOrderCommand.execute();

        for (CartDTO cartItem : cartItems) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrderId(order.getId());
            orderItem.setProductId(cartItem.getProductId());
            orderItem.setPrice(cartItem.getProductPrice());

            Command insertItemCommand = new InsertOrderItem(orderItem);
            insertItemCommand.execute();
        }

        UserOrderProcess userProcess = new UserOrderProcess(cartItems, userId, this);
        userProcess.setOrderId(order.getId());
        System.out.println("🍵Saved Order: " +order.getId());

        OrderState currentState = getStateFromStatus(order.getStatus());
        OrderContext context = new OrderContext(currentState);
        context.attach(new UserObserver());
        context.attach(new AdminObserver());
        context.attach(userProcess);
        orderContextMap.put(order.getId(), context);

        return order.getId();
    }

    public List<OrderDTO> getOrderHistoryByUserId(int userId) {
        List<Order> orders = orderMapper.getOrdersByUserId(userId);
        List<OrderDTO> result = new ArrayList<>();

        for (Order order : orders) {
            OrderDTO dto = new OrderDTO();
            dto.setOrderId(order.getId());
            dto.setStatus(order.getStatus());

            List<OrderItemDTO> items = orderMapper.getOrderItemsWithProduct(order.getId());
            dto.setItems(items);

            result.add(dto);
        }

        return result;
    }

    public List<OrderDTO> getAllOrders() {
        List<Order> orders = orderMapper.getAllOrders();
        List<OrderDTO> result = new ArrayList<>();

        for (Order order : orders) {
            OrderDTO dto = new OrderDTO();
            dto.setOrderId(order.getId());
            dto.setStatus(order.getStatus());

            List<OrderItemDTO> items = orderMapper.getOrderItemsWithProduct(order.getId());
            dto.setItems(items);

            result.add(dto);
        }

        return result;
    }

    public String getOrderStatus(int orderId) {
        return orderMapper.getOrderStatusById(orderId);
    }

    public void updateOrderStatus(int orderId, String newStatus) {
        String currentStatus = this.getOrderStatus(orderId);

        Command command = new UpdateOrderStatusCommand(orderId, newStatus);
        command.execute();

        OrderContext context = orderContextMap.get(orderId);
        if (context != null) {
            context.changeState(newStatus);
        }
    }

    public OrderState getStateFromStatus(String status) {
        return switch (status) {
            case "Processing" -> new ProcessingState();
            case "Preparing" -> new PreparingState();
            case "Completed" -> new CompletedState();
            case "Cancelled" -> new CancelledState();
            default -> throw new IllegalStateException("Unknown state: " + status);
        };
    }
}
