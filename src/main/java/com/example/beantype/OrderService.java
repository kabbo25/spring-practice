package com.example.beantype;

public class OrderService {
    public OrderService(PaymentGateway gateway) {
        Log.step("OrderService created, got " + gateway.getClass().getSimpleName()
                + " (asked for PaymentGateway)");
    }
}
