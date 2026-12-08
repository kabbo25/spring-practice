package com.example.beantype;

public class RefundService {
    public RefundService(BkashGateway gateway) {
        Log.step("RefundService created, got " + gateway.getClass().getSimpleName()
                + " (asked for BkashGateway)");
    }
}
