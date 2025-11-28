package com.example.ruangseduh.service.templatePattern;

import com.example.ruangseduh.model.transaction.CartDTO;
import com.example.ruangseduh.observer.OrderObserver;
import com.example.ruangseduh.service.OrderService;
import com.example.ruangseduh.state.OrderContext;
import com.example.ruangseduh.state.OrderState;

import java.util.List;

public class UserOrderProcess extends OrderProcessTemplate implements OrderObserver {

    private List<CartDTO> cartItems;
    private int userId;
    private OrderService orderService;

    public UserOrderProcess(List<CartDTO> cartItems, int userId, OrderService orderService) {
        this.cartItems = cartItems;
        this.userId = userId;
        this.orderService = orderService;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    @Override
    protected void placeOrder() {
        System.out.println("📦 User checked out the order.");
        this.orderId = orderService.saveOrder(cartItems, userId);
        System.out.println("Save order: " +orderId);
    }

    @Override
    protected void waitForOrder() {

        System.out.println("⏳ Waiting for order " +this.orderId);
        String currentStatus = orderService.getOrderStatus(this.orderId);

        if ("Completed".equalsIgnoreCase(currentStatus) || "Cancelled".equalsIgnoreCase(currentStatus)) {
            finishOrder();
        } else {
            System.out.println("🕒 Order is still in progress: " + currentStatus);
        }
    }

    @Override
    protected void finishOrder() {
        String status = orderService.getOrderStatus(this.orderId);

        if ("Completed".equalsIgnoreCase(status)) {
            System.out.println("🍵 User's order is completed and ready to enjoy.");
        } else if ("Cancelled".equalsIgnoreCase(status)) {
            System.out.println("🍵 Order was cancelled. Clearing up...");
        } else {
            System.out.println("Unexpected final state: " + status);
        }
    }

    @Override
    public void update(String message) {
        System.out.println("🔔 [UserOrderProcess] Received notification: " + message);
        waitForOrder();
    }
}
