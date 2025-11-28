package com.example.ruangseduh.state;

import com.example.ruangseduh.observer.OrderObserver;

import java.util.ArrayList;
import java.util.List;

public class OrderContext {
    private OrderState currentState;
    private final List<OrderObserver> observers = new ArrayList<>();

    public OrderContext(OrderState state) {
        this.currentState = state;
    }

    public void setState(OrderState state) {
        this.currentState = state;
    }

    public void changeState(String newState) {
        currentState.handleStatusChange(this, newState);
    }

    public void attach(OrderObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers(String message) {
        for (OrderObserver observer : observers) {
            observer.update(message);
        }
    }
}
