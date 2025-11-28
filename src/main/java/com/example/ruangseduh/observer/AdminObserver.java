package com.example.ruangseduh.observer;

public class AdminObserver implements OrderObserver {
    @Override
    public void update(String message) {
        System.out.println("🔔 Admin Notification: " + message);
    }
}
