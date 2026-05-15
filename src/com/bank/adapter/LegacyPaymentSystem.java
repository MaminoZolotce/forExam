package com.bank.adapter;

public class LegacyPaymentSystem {
    public void makeOldPayment(String user, double amount) {
        System.out.println("Legacy System processed payment of $" + amount + " for " + user);
    }
}
