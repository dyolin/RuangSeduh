package com.example.ruangseduh.state;

public class CancelledState implements OrderState{
    @Override
    public void handleStatusChange(OrderContext context, String newState) {
        System.out.println("❗Order is Cancelled. Order transaction is closed.");
    }
}
