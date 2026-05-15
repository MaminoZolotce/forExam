package com.bank.decorator;

public class BasicOperation implements BankOperation {
    private String name;
    public BasicOperation(String name) { this.name = name; }
    
    @Override
    public String getDescription() { return "Operation: " + name; }
}
