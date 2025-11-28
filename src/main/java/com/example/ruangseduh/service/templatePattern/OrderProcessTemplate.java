package com.example.ruangseduh.service.templatePattern;

public abstract class OrderProcessTemplate {

    protected int orderId;

    public final void processOrder() {
        placeOrder();
        waitForOrder();
        finishOrder();
    }

    protected abstract void placeOrder();
    protected abstract void waitForOrder();
    protected abstract void finishOrder();
}
