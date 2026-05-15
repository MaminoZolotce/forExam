package com.bank.model;

import com.bank.observer.Observer;
import com.bank.state.AccountState;
import com.bank.state.ActiveState;
import com.bank.strategy.InterestStrategy;
import java.util.ArrayList;
import java.util.List;

public class Account {
    private String owner;
    private double balance;
    private AccountState state;
    private InterestStrategy interestStrategy;
    private List<Observer> observers = new ArrayList<>();

    public Account(String owner, InterestStrategy strategy) {
        this.owner = owner;
        this.balance = 0.0;
        this.state = new ActiveState();
        this.interestStrategy = strategy;
    }

    public void addObserver(Observer observer) { observers.add(observer); }

    public void notifyObservers(String message) {
        for (Observer obs : observers) {
            obs.update("Account [" + owner + "]: " + message);
        }
    }

    public void setState(AccountState state) {
        this.state = state;
        notifyObservers("Account state changed.");
    }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public String getOwner() { return owner; }

    public void deposit(double amount) { state.deposit(this, amount); }
    public void withdraw(double amount) { state.withdraw(this, amount); }

    public void applyInterest() {
        double interest = interestStrategy.calculateInterest(balance);
        deposit(interest);
    }
}
