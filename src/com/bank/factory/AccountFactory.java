package com.bank.factory;

import com.bank.model.Account;
import com.bank.strategy.CheckingStrategy;
import com.bank.strategy.SavingsStrategy;

public class AccountFactory {
    public static Account createAccount(String type, String owner) {
        if ("SAVINGS".equalsIgnoreCase(type)) {
            return new Account(owner, new SavingsStrategy());
        } else if ("CHECKING".equalsIgnoreCase(type)) {
            return new Account(owner, new CheckingStrategy());
        }
        throw new IllegalArgumentException("Unknown account type");
    }
}
