package com.example.beantype;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Spring creates singletons in REGISTRATION order, so registering the services in a
 * fixed order lets us choose which one asks for the gateway first.
 *
 * Before a @Bean is created, Spring only knows its type from the method's return type
 * (PaymentGateway). After it is created, Spring also checks the real object (BkashGateway).
 */
public class Main {

    public static void main(String[] args) {
        run("RefundService first, @Bean returns PaymentGateway",
                InterfaceReturnConfig.class, RefundService.class, OrderService.class);
    }

    private static void run(String title, Class<?> config, Class<?> first, Class<?> second) {
        System.out.println("\n=== " + title + " ===");
        Log.reset();
        var ctx = new AnnotationConfigApplicationContext();
        ctx.register(config, first, second);
        try {
            var declared = config.getMethod("gateway").getReturnType().getSimpleName();
            System.out.println("   bean 'gateway' declared type (what Spring sees BEFORE creating it): " + declared);
        } catch (NoSuchMethodException e) {
            throw new IllegalStateException(e);
        }
        try {
            ctx.refresh();
            System.out.println("   RESULT: OK");
        } catch (Exception e) {
            System.out.println("   RESULT: FAILED");
            Throwable root = e;
            while (root.getCause() != null) root = root.getCause();
            System.out.println("   " + root.getClass().getSimpleName() + ": " + root.getMessage());
        } finally {
            ctx.close();
        }
    }
}
