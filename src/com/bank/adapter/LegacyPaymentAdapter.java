package com.bank.adapter;
import com.bank.model.Account;

public class LegacyPaymentAdapter implements ModernPaymentGateway {
    private LegacyPaymentSystem legacySystem;

    public LegacyPaymentAdapter(LegacyPaymentSystem legacySystem) {
        this.legacySystem = legacySystem;
    }

    @Override
    public void processPayment(Account account, double amount) {
        account.withdraw(amount);
        legacySystem.makeOldPayment(account.getOwner(), amount);
    }
}
