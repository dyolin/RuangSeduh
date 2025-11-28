package com.example.ruangseduh.state;

public class CompletedState implements OrderState{
    @Override
    public void handleStatusChange(OrderContext context, String newState) {
        System.out.println("❗Order has been completed. Order transaction is closed.");
    }
}
