package com.example.ruangseduh.state;

public class ProcessingState implements OrderState {
    @Override
    public void handleStatusChange(OrderContext context, String newState) {
        switch (newState) {
            case "Preparing":
                context.setState(new PreparingState());
                context.notifyObservers("🍵 Order moved to Preparing.");
                break;
            case "Cancelled":
                context.setState(new CancelledState());
                context.notifyObservers("🍵 Order has been cancelled.");
                break;
            default:
                System.out.println("❗Invalid transition from Processing.");
        }
    }
}
