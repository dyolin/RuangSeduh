package com.example.ruangseduh.state;

public interface OrderState {
    void handleStatusChange(OrderContext context, String newState);
}
