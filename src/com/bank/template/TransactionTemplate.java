package com.bank.template;

public abstract class TransactionTemplate {
    public final void processTransaction() {
        authenticate();
        executeTransfer();
        printReceipt();
    }

    private void authenticate() { System.out.println("Authenticating user..."); }
    protected abstract void executeTransfer();
    private void printReceipt() { System.out.println("Receipt generated."); }
}
