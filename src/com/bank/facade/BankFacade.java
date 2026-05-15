package com.bank.facade;

import com.bank.command.DepositCommand;
import com.bank.command.TransactionManager;
import com.bank.factory.AccountFactory;
import com.bank.model.Account;
import com.bank.observer.SmsNotifier;

public class BankFacade {
    private TransactionManager manager = new TransactionManager();

    public Account openAccount(String type, String owner) {
        Account account = AccountFactory.createAccount(type, owner);
        account.addObserver(new SmsNotifier());
        System.out.println("Opened " + type + " account for " + owner);
        return account;
    }

    public void depositFunds(Account account, double amount) {
        manager.executeCommand(new DepositCommand(account, amount));
    }

    public void undoLastOperation() {
        manager.undoLast();
    }
}
