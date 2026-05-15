package com.bank.state;
import com.bank.model.Account;

public class FrozenState implements AccountState {
    @Override
    public void deposit(Account account, double amount) {
        System.out.println("Error: Account is frozen. Cannot deposit.");
    }

    @Override
    public void withdraw(Account account, double amount) {
        System.out.println("Error: Account is frozen. Cannot withdraw.");
    }
}
