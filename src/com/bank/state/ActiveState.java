package com.bank.state;
import com.bank.model.Account;

public class ActiveState implements AccountState {
    @Override
    public void deposit(Account account, double amount) {
        account.setBalance(account.getBalance() + amount);
        account.notifyObservers("Deposited: $" + amount + ". New balance: $" + account.getBalance());
    }

    @Override
    public void withdraw(Account account, double amount) {
        if (account.getBalance() >= amount) {
            account.setBalance(account.getBalance() - amount);
            account.notifyObservers("Withdrawn: $" + amount + ". New balance: $" + account.getBalance());
        } else {
            System.out.println("Error: Insufficient funds.");
        }
    }
}
