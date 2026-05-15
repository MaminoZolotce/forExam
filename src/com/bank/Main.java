package com.bank;

import com.bank.adapter.LegacyPaymentAdapter;
import com.bank.adapter.LegacyPaymentSystem;
import com.bank.adapter.ModernPaymentGateway;
import com.bank.decorator.BankOperation;
import com.bank.decorator.BasicOperation;
import com.bank.decorator.LoggingDecorator;
import com.bank.facade.BankFacade;
import com.bank.iterator.TransactionHistory;
import com.bank.model.Account;
import com.bank.state.FrozenState;
import com.bank.template.TransactionTemplate;
import com.bank.template.WireTransfer;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. FACADE, FACTORY, OBSERVER, STRATEGY ===");
        BankFacade bank = new BankFacade();
        Account myAccount = bank.openAccount("SAVINGS", "Ayan");
        
        bank.depositFunds(myAccount, 1000);
        myAccount.applyInterest();

        System.out.println("\n=== 2. COMMAND (UNDO) ===");
        bank.undoLastOperation();

        System.out.println("\n=== 3. STATE (FROZEN ACCOUNT) ===");
        myAccount.setState(new FrozenState());
        bank.depositFunds(myAccount, 500);

        System.out.println("\n=== 4. DECORATOR ===");
        BankOperation operation = new BasicOperation("Transfer Setup");
        BankOperation loggedOperation = new LoggingDecorator(operation);
        System.out.println(loggedOperation.getDescription());

        System.out.println("\n=== 5. TEMPLATE METHOD ===");
        TransactionTemplate transfer = new WireTransfer();
        transfer.processTransaction();

        System.out.println("\n=== 6. ADAPTER ===");
        myAccount.setState(new com.bank.state.ActiveState());
        ModernPaymentGateway adapter = new LegacyPaymentAdapter(new LegacyPaymentSystem());
        adapter.processPayment(myAccount, 200);

        System.out.println("\n=== 7. ITERATOR ===");
        TransactionHistory history = new TransactionHistory();
        history.addRecord("Deposit $1000");
        history.addRecord("Interest applied");
        history.addRecord("Legacy Payment $200");
        
        for (String record : history) {
            System.out.println("History Log: " + record);
        }
    }
}
