package com.example.beantype;

public class BkashGateway implements PaymentGateway {
    public BkashGateway() {
        Log.step("new BkashGateway()  <- real object now exists, its real type is known");
    }

    @Override
    public String pay(int amount) {
        return "bKash paid " + amount;
    }

    public String refund(int amount) {
        return "bKash refunded " + amount;
    }
}
