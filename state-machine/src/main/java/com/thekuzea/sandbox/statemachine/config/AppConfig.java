package com.thekuzea.sandbox.statemachine.config;

import java.time.Clock;
import java.util.function.Supplier;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Supplier<Clock> clockSupplier() {
        return Clock::systemUTC;
    }
}
