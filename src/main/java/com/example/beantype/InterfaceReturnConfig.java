package com.example.beantype;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** The problem: the factory method's declared return type is the INTERFACE. */
@Configuration
public class InterfaceReturnConfig {
    @Bean
    public PaymentGateway gateway() {
        Log.step("@Bean gateway() called");
        return new BkashGateway();
    }
}
