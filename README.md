# Spring: @Bean with an interface return type vs. creation order

`gateway()` declares `PaymentGateway` but returns a `BkashGateway`.
`OrderService` injects `PaymentGateway`; `RefundService` injects `BkashGateway`.

Before a `@Bean` is created, Spring only knows its **declared return type**. So when
`RefundService` is created first, Spring asks "is `PaymentGateway` a `BkashGateway`?",
gets no, and startup fails with `NoSuchBeanDefinitionException`.

This project registers `RefundService` before `OrderService` to show that failure.

## Run (Java 25, Maven)

```bash
mvn spring-boot:run
```

```
=== RefundService first, @Bean returns PaymentGateway ===
   bean 'gateway' declared type (what Spring sees BEFORE creating it): PaymentGateway
   RESULT: FAILED
   NoSuchBeanDefinitionException: No qualifying bean of type 'com.example.beantype.BkashGateway' available
```

## Try it

- **Make it work by order:** in `Main.java`, swap `RefundService.class` and `OrderService.class`.
  `OrderService` creates the gateway first, then Spring can see the real object. It works, but only by luck.
- **Fix it properly:** in `InterfaceReturnConfig.java`, change the return type of `gateway()` to `BkashGateway`.
  Now the order doesn't matter.

A visual explanation is in [`docs/bean-type-order.html`](docs/bean-type-order.html).
