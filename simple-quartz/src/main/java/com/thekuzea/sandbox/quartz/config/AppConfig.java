package com.thekuzea.sandbox.quartz.config;

import java.util.Properties;

import lombok.extern.slf4j.Slf4j;
import org.quartz.SchedulerException;

import static com.thekuzea.sandbox.quartz.support.PropertiesUtils.readProperties;

@Slf4j
public class AppConfig {

    public static void initApp() {
        try {
            log.debug("Initializing App");
            final Properties properties = readAppProperties();

            // Initialize Quartz engine
            final QuartzConfig quartzConfig = new QuartzConfig(properties);
            quartzConfig.initBillingScheduler();
        } catch (SchedulerException e) {
            log.error("Unable to start App", e);
            throw new IllegalStateException(e);
        }
    }

    private static Properties readAppProperties() {
        log.debug("Reading App properties");

        final Properties properties = readProperties("application.properties");
        log.debug("App properties: {}", properties);

        return properties;
    }
}
