package com.thekuzea.sandbox.quartz.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "billing.job")
public class BillingJobProperties {

    private String filePath;

    private int batchSize;

    private Trigger trigger;

    @Data
    public static class Trigger {

        private String cronExpression;

        private int repeatCount;

        private int repeatIntervalMillis;

        private int startDelay;
    }
}
