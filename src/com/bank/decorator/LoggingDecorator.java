package com.bank.decorator;

public class LoggingDecorator implements BankOperation {
    private BankOperation wrappedOperation;

    public LoggingDecorator(BankOperation operation) {
        this.wrappedOperation = operation;
    }

    @Override
    public String getDescription() {
        return wrappedOperation.getDescription() + " [LOGGED TO SYSTEM]";
    }
}
