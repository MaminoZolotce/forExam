package com.bank.strategy;

public class CheckingStrategy implements InterestStrategy {
    @Override
    public double calculateInterest(double balance) {
        return balance * 0.01;
    }
}
