package com.bank.adapter;
import com.bank.model.Account;

public interface ModernPaymentGateway {
    void processPayment(Account account, double amount);
}
