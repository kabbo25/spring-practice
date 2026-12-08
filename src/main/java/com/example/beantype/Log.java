package com.example.beantype;

final class Log {
    private static int n;
    static void reset() { n = 0; }
    static void step(String msg) { System.out.printf("   %d. %s%n", ++n, msg); }
}
