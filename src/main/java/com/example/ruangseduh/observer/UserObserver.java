package com.example.ruangseduh.observer;

public class UserObserver implements OrderObserver{
    @Override
    public void update(String message) {
        System.out.println("🔔 User Notification: " + message);
    }
}
