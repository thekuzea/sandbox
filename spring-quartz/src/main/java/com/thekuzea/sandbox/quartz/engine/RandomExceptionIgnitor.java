package com.thekuzea.sandbox.quartz.engine;

import java.security.SecureRandom;
import java.util.List;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class RandomExceptionIgnitor {

    private static final double PROBABILITY = 0.2;

    private static final SecureRandom RANDOM = new SecureRandom();

    private static final List<RuntimeException> EXCEPTIONS = List.of(
            new IllegalArgumentException("Invalid argument"),
            new IllegalStateException("Illegal state"),
            new NullPointerException("Something was null"),
            new UnsupportedOperationException("Operation not supported"),
            new RuntimeException("Just a runtime exception")
    );

    public static void maybeThrowRandomException() {
        if (RANDOM.nextDouble() < PROBABILITY) {
            final int index = RANDOM.nextInt(EXCEPTIONS.size());
            throw EXCEPTIONS.get(index);
        }
    }
}
