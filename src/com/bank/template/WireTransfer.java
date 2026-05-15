package com.bank.template;

public class WireTransfer extends TransactionTemplate {
    @Override
    protected void executeTransfer() {
        System.out.println("Executing international wire transfer...");
    }
}
