package com.bank.observer;

public class SmsNotifier implements Observer {
    @Override
    public void update(String message) {
        System.out.println("[SMS Notification] " + message);
    }
}
