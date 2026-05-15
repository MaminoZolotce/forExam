package com.bank.strategy;

public class SavingsStrategy implements InterestStrategy {
    @Override
    public double calculateInterest(double balance) {
        return balance * 0.05;
    }
}
