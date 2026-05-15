package com.bank.state;
import com.bank.model.Account;

public interface AccountState {
    void deposit(Account account, double amount);
    void withdraw(Account account, double amount);
}
