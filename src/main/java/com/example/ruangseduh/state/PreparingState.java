package com.example.ruangseduh.state;

public class PreparingState implements OrderState {
    @Override
    public void handleStatusChange(OrderContext context, String newState) {
        switch (newState) {
            case "Completed":
                context.setState(new CompletedState());
                context.notifyObservers("🍵 Order has been completed.");
                break;
            case "Cancelled":
                context.setState(new CancelledState());
                context.notifyObservers("🍵 Order has been cancelled.");
            default:
                System.out.println("❗Invalid transition from Processing.");
        }
    }
}
